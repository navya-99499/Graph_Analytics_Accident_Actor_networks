import java.io.IOException;
import java.util.HashMap;
import java.util.Map;

import org.apache.hadoop.conf.Configuration;
import org.apache.hadoop.fs.Path;
import org.apache.hadoop.io.LongWritable;
import org.apache.hadoop.io.Text;

import org.apache.hadoop.mapreduce.Job;
import org.apache.hadoop.mapreduce.Mapper;
import org.apache.hadoop.mapreduce.Reducer;

import org.apache.hadoop.mapreduce.Counter;
import org.apache.hadoop.mapreduce.lib.input.FileInputFormat;
import org.apache.hadoop.mapreduce.lib.output.FileOutputFormat;

/**
 * Project 2 – Movie Actor Collaboration Graph
 * Task 2 – MapReduce (Degree Count + Popular Co-Actors)
 *
 * JOB 1: Reads ActorCollaboration.net
 *        - Extracts actor names
 *        - Extracts edges
 *        - Counts degree of each actor
 *        - COUNTS numberOfNodes and numberOfEdges using Hadoop Counters
 *
 * JOB 2: Reads Job 1 output
 *        - Receives numberOfNodes and numberOfEdges from Job 1
 *        - Computes averageDegree = (2 * numberOfEdges) / numberOfNodes
 *        - Prints actors whose degree > averageDegree
 */
public class PopularCoActor {
	private static final String GRAPH = "GRAPH";
	private static final String NODE_COUNT = "NODE_COUNT";
	private static final String EDGE_COUNT = "EDGE_COUNT";
	private static final String DEGREE_COUNT_KEY = "DegreeCount";
    // ============================================================
    //  JOB 1 — DEGREE COUNT
    // ============================================================
	// Mapper for Job 1: Extract actor names and edges, count nodes and edges
    public static class DegreeMapper extends Mapper<LongWritable, Text, Text, Text> {
        @Override
        public void map(LongWritable key, Text value, Context context) throws IOException, InterruptedException {
            String line = value.toString().trim();
            // Count nodes --> v;1013;{actorName:Helen Shaver}
            if (line.startsWith("v;")) {
				context.getCounter(GRAPH, NODE_COUNT).increment(1);

                String[] parts = line.split(";");
                String actorId = parts[1];

                String labelPart = parts[2]; // {actorName:Some Name}
                String actorName = labelPart.replace("{actorName:", "").replace("}", "").trim();

				// OUTPUT: Key = actorId, Value = "NAME:<actorName>" for node record, or "EDGE:<neighbourId>" for edge record
                context.write(new Text(actorId), new Text("NAME:" + actorName));
            }

            // Count edges --> e;1013;4969;1.0
            else if (line.startsWith("e;")) {
				context.getCounter(GRAPH, EDGE_COUNT).increment(1);

                String[] parts = line.split(";");
                String id1 = parts[1];
                String id2 = parts[2];

				// OUTPUT: Key = actorId, Value = "NAME:<actorName>" for node record, or "EDGE:<neighbourId>" for edge record
                context.write(new Text(id1), new Text("EDGE:" + id2));
                context.write(new Text(id2), new Text("EDGE:" + id1));
            }
        }
    }

	// Reducer for Job 1: Calculate degree for each actor
    public static class DegreeReducer extends Reducer<Text, Text, Text, Text> {
        @Override
        public void reduce(Text key, Iterable<Text> values, Context context) throws IOException, InterruptedException {
			// INPUT: Key = actorId, Values = ["NAME:<actorName>", "EDGE:<id>", "EDGE:<id>", ...]
            String actorName = "";
            int degreeCount = 0;

            for (Text val : values) {
                String v = val.toString();
                if (v.startsWith("NAME:")) {
                    actorName = v.replace("NAME:", "").trim();
                } else if (v.startsWith("EDGE:")) {
                    degreeCount++;
                }
            }
            String out = "ActorNodeID:" + key.toString() + ",ActorName:" + actorName + ",DegreeCount:" + degreeCount;

			// OUTPUT: Key = "ActorNodeID:<id>,ActorName:<name>,DegreeCount:<count>", Value = ""
            context.write(new Text(out), new Text(""));
        }
    }

    // ============================================================
    //  JOB 2 — POPULAR CO-ACTORS
    // ============================================================
	// Mapper for Job 2: Read degree output and forward actorId, actorName, degree
    public static class PopularMapper extends Mapper<LongWritable, Text, Text, Text> {
        @Override
        public void map(LongWritable key, Text value, Context context) throws IOException, InterruptedException {
            String line = value.toString().trim();
            if (line.length() == 0) return;

            if (!line.contains(DEGREE_COUNT_KEY)) return;

            String[] parts = line.split(",");
            String actorId = parts[0].split(":")[1];
            String actorName = parts[1].split(":")[1];
            String degree = parts[2].split(":")[1];

            context.write(new Text(actorId), new Text(actorName + ":" + degree));
        }
    }

	// Reducer for Job 2: Compare with average degree and output popular actors
    public static class PopularReducer extends Reducer<Text, Text, Text, Text> {
        private Map<String, String> nameMap = new HashMap<>();
        private Map<String, Integer> degreeMap = new HashMap<>();
        private long numberOfNodes;
        private long numberOfEdges;

        @Override
        protected void setup(Context context) throws IOException, InterruptedException {
            Configuration conf = context.getConfiguration();
            numberOfNodes = conf.getLong("NUMBER_OF_NODES", 0);
            numberOfEdges = conf.getLong("NUMBER_OF_EDGES", 0);
        }

        @Override
        public void reduce(Text key, Iterable<Text> values, Context context) throws IOException {
			// INPUT (from Job 1 output): "ActorNodeID:<id>,ActorName:<name>,DegreeCount:<count>"
            for (Text v : values) {
                String[] parts = v.toString().split(":");
                String actorName = parts[0];
                int degree = Integer.parseInt(parts[1]);

                nameMap.put(key.toString(), actorName);
                degreeMap.put(key.toString(), degree);
            }
        }
		
		private void writePopularActors(Context context, double averageDegree) throws IOException, InterruptedException {
			System.out.println("AverageDegree = " + averageDegree);
			for (String actorId : degreeMap.keySet()) {
				int degree = degreeMap.get(actorId);
				if (degree > averageDegree) {
					String name = nameMap.get(actorId);
					String out = "ActorNodeID:" + actorId + ",ActorName:" + name + ",TotalCoActors:" + degree;
					// OUTPUT: Key = actorId, Value = "<actorName>:<degree>"
					context.write(new Text(out), new Text(""));
				}
			}
		}

        @Override
        protected void cleanup(Context context) throws IOException, InterruptedException {
			double averageDegree = (numberOfEdges * 2.0) / numberOfNodes;
			writePopularActors(context, averageDegree);
        }
    }

    // ============================================================
    //  MAIN DRIVER — RUN JOB1 THEN JOB2
    // ============================================================
    public static void main(String[] args) throws Exception {
        if (args.length < 3) {
            System.out.println("Usage: hadoop jar file.jar PopularCoActor <input> <output1> <output2>");
            return;
        }

        Path inputPath = new Path(args[0]);
        Path outputPath1 = new Path(args[1]);
        Path outputPath2 = new Path(args[2]);

        Configuration conf = new Configuration();

        // --------------------
        // RUN JOB 1
        // --------------------
        Job job1 = Job.getInstance(conf, "Degree Count Job");
        job1.setJarByClass(PopularCoActor.class);

        job1.setMapperClass(DegreeMapper.class);
        job1.setReducerClass(DegreeReducer.class);

        job1.setOutputKeyClass(Text.class);
        job1.setOutputValueClass(Text.class);

        FileInputFormat.addInputPath(job1, inputPath);
        FileOutputFormat.setOutputPath(job1, outputPath1);

        job1.waitForCompletion(true);

        // Retrieve graph statistics from Job 1 counters to be reused in Job 2
        long nodeCount = job1.getCounters().findCounter(GRAPH, NODE_COUNT).getValue();
        long edgeCount = job1.getCounters().findCounter(GRAPH, EDGE_COUNT).getValue();

        // Pass values to Job 2
        Configuration conf2 = new Configuration();
        conf2.setLong("NUMBER_OF_NODES", nodeCount);
        conf2.setLong("NUMBER_OF_EDGES", edgeCount);

        // --------------------
        // RUN JOB 2
        // --------------------
        Job job2 = Job.getInstance(conf2, "Popular CoActors Job");
        job2.setJarByClass(PopularCoActor.class);

        job2.setMapperClass(PopularMapper.class);
        job2.setReducerClass(PopularReducer.class);

        job2.setNumReduceTasks(1);  // MUST BE 1 for correct average

        job2.setOutputKeyClass(Text.class);
        job2.setOutputValueClass(Text.class);

        FileInputFormat.addInputPath(job2, outputPath1);
        FileOutputFormat.setOutputPath(job2, outputPath2);

        job2.waitForCompletion(true);
    }
}