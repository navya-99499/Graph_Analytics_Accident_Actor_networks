# 🚨 Graph Analysis & Distributed Processing using Python and Hadoop

This project implements **graph analytics and distributed data processing** on real-world datasets using:

-  Python (Graph Analysis & Visualization)
-  Hadoop MapReduce (Scalable Graph Processing)

The goal is to extract meaningful insights from complex networks by identifying **accident-prone regions** and **popular co-actors**.

---

## 🧠 Problem Overview

### 🔹 Task 1: Graph Analysis (Python)

Analyze an accident dataset where:
- Nodes → Accident locations  
- Edges → Locations within 10 km  

🎯 Objectives:
- Detect **Top 3 Accident-Prone Regions (Communities)**
- Identify **Epicenter (central node)** of each region
- Visualize regions using an **interactive geospatial map**

---

### 🔹 Task 2: Distributed Graph Processing (Hadoop MapReduce)

Analyze actor collaboration network:
- Nodes → Actors  
- Edges → Co-acting relationships  

🎯 Objectives:
- Compute **degree of each actor**
- Identify **popular co-actors (degree > average degree)**

Implemented using a **two-stage MapReduce pipeline**:
- Job 1 → Degree Computation  
- Job 2 → Popular Actor Identification  

---
## 🔄 Project Workflow / Approach

This project was completed in two parts: **Python-based graph analysis** and **Hadoop MapReduce-based distributed processing**.

### **Task 1: Accident Graph Analysis using Python**

#### **1. Data Understanding**
- Loaded the `Accident.net` graph dataset, where:
  - **Nodes** represent accident locations
  - **Edges** connect locations that occurred within 10 km of each other :contentReference[oaicite:0]{index=0}

#### **2. Graph Construction**
- Parsed the `.net` file
- Extracted node IDs, latitude, and longitude labels
- Built an undirected graph for analysis

#### **3. Community Detection**
- Applied a community detection algorithm to identify accident-prone regions
- Interpreted each **community** as an accident-prone region, following the project requirement :contentReference[oaicite:1]{index=1}

#### **4. Top 3 Region Identification**
- Ranked communities by number of nodes
- Selected the **top 3 largest communities** as the most accident-prone regions :contentReference[oaicite:2]{index=2}

#### **5. Epicenter Detection**
- For each top community, identified the most central accident location as the **epicenter**
- Used graph-centrality logic to determine the most influential node inside each region
- Generated structured output containing:
  - Community ID
  - Epicenter location
  - Number of nodes
  - Number of edges
  - Community density :contentReference[oaicite:3]{index=3}

#### **6. Geographical Visualization**
- Plotted the top 3 accident-prone regions on an interactive map
- Used different colors for each region
- Highlighted epicenters using distinct markers
- Added user-friendly controls such as region filtering and map navigation tools :contentReference[oaicite:4]{index=4}

---

### **Task 2: Actor Collaboration Analysis using Hadoop MapReduce**

#### **1. Data Understanding**
- Loaded the `ActorCollaboration.net` dataset, where:
  - **Nodes** represent actors
  - **Edges** represent co-acting relationships :contentReference[oaicite:5]{index=5}

#### **2. Environment Setup**
- Configured Hadoop in a Linux / WSL environment
- Started DFS and YARN services
- Prepared HDFS input directories for MapReduce execution :contentReference[oaicite:6]{index=6}

#### **3. Job 1: Degree Computation**
- Implemented a mapper to:
  - Read actor nodes
  - Read collaboration edges
  - Emit actor relationships
- Implemented a reducer to:
  - Count the degree of each actor
  - Store actor name and total co-actors
- Used Hadoop counters to compute:
  - Total number of nodes
  - Total number of edges :contentReference[oaicite:7]{index=7}

#### **4. Job 2: Popular Co-Actor Identification**
- Read the output of Job 1
- Computed average degree using:

  `Average Degree = (2 × Number of Edges) / Number of Nodes`

- Filtered actors whose degree was greater than the average degree
- Produced the final list of **popular co-actors** :contentReference[oaicite:8]{index=8}

#### **5. Output Post-Processing**
- Exported MapReduce output from HDFS to the local system
- Cleaned and converted the results into CSV format for easier analysis in spreadsheets :contentReference[oaicite:9]{index=9}

#### **6. Insight Generation**
- Analyzed the top 50 popular co-actors
- Derived insights such as:
  - genre distribution
  - domestic vs international career spread
- Summarized findings using charts and supporting analysis files, as required in the project brief :contentReference[oaicite:10]{index=10}

---

### **Overall Approach**
- Used **graph theory** to model relationships in both datasets
- Applied **community detection and centrality analysis** for accident hotspot identification
- Used **distributed computing with Hadoop MapReduce** for scalable actor network processing
- Combined analytics, visualization, and large-scale processing into one end-to-end project
---

## 📊 Key Results

### 🚗 Accident Analysis

- Total Communities: **130**
- Top 3 Regions identified:

- CommunityID:267 → Epicenter: (51.567777, -0.061357)  
- CommunityID:10 → Epicenter: (51.428805, -0.421131)  
- CommunityID:158 → Epicenter: (51.535714, -0.246856)  

---

### 🎬 Actor Collaboration Analysis

- Computed actor degrees using MapReduce  
- Identified actors with **above-average collaborations**  
- Generated structured outputs for analysis  

---

## 📊 Insights from Top 50 Popular Co-Actors

### 🌍 Domestic vs International Career Distribution

<img width="600" height="500" alt="image" src="https://github.com/user-attachments/assets/c2f98289-672d-4897-80ef-5c7f360d9ee9" />


-  66% actors have international careers  
-  34% actors are primarily domestic  
- Indicates strong global collaboration trends  

---

### 🎭 Genre Distribution Among Top Co-Actors

<img width="600" height="500" alt="image" src="https://github.com/user-attachments/assets/b5380d04-059a-4e55-9432-7adfdffe2ec6" />


-  Drama (50) and Thriller (49) dominate  
-  Action, Comedy, Romance are highly frequent  
-  Niche genres have minimal presence  

---

## 🗺️ Visualization Features

- Interactive Plotly Map  
- Region-based color encoding:
  - 🔴 Region 1  
  - 🔵 Region 2  
  - 🟢 Region 3  
- 🎯 Epicenters highlighted distinctly  
- 🔍 Zoom, hover, and filtering enabled  

<img width="600" height="500" alt="image" src="https://github.com/user-attachments/assets/9b04eefc-2843-4209-8836-d8c8dc20c657" />


---

## ⚙️ Tech Stack

-  Python (NetworkX, Pandas, NumPy)  
-  Plotly (Visualization)  
-  Hadoop MapReduce (Java)  
-  HDFS (Distributed Storage)  

---

## ⚙️ System Requirements

### 🔹 Python Environment (Task 1)
- Python 3.x  
- pandas  
- numpy  
- networkx  
- matplotlib  
- plotly  
- scikit-learn  
- jupyter  

---

### 🔹 Hadoop Environment (Task 2)
- Java JDK 8 or higher  
- Hadoop 3.x  
- Linux / WSL (recommended)  

Ensure Hadoop services are running before executing MapReduce jobs.

---

## 📂 Project Structure

```
Graph_Analytics_Accident_Actor_networks/
│
├── data/
│   ├── Accident.net
│   ├── ActorCollaboration.net
│
├── notebooks/
│   └── accident_graph_analysis.ipynb
│
├── src/
│   └── PopularCoActor.java
│
├── results/
│   ├── output_task1.txt
│   ├── output_task2_part1.txt
│   ├── output_task2_part2.txt
│   ├── popular_coactors.csv
│   ├── popular_coactors_inference_1.xlsx
│   └── popular_coactors_inference2.xlsx
│
├── docs/
│   ├── Fall-2025-DASC-5306-Project2-Description.pdf
│   ├── ReadME_Task1.docx
│   └── Ubuntu_Setup.txt
│
├── README.md
├── requirements.txt
├── .gitignore
```
---

## ▶️ How to Run

### 🔹 Task 1 (Python)

pip install -r requirements.txt  
jupyter notebook notebooks/accident_graph_analysis.ipynb  

---

### 🔹 Task 2 (Hadoop MapReduce)

### Compile Java code  
javac -d classes -cp "$(hadoop classpath)" PopularCoActor.java  

### Create JAR file  
jar -cvf popularcoactor.jar -C classes .  

### Run MapReduce job  
hadoop jar popularcoactor.jar PopularCoActor input output1 output2  

---

## 💡 Key Insights

✔️ Graph-based clustering identifies high-risk accident zones  
✔️ Centrality measures detect epicenters  
✔️ MapReduce enables scalable large graph processing  
✔️ Combined approach → end-to-end analytics pipeline  

---

## 🚀 Key Takeaway

This project demonstrates:

-  Advanced graph analytics  
-  Distributed computing using Hadoop  
-  Real-world data insights generation  




