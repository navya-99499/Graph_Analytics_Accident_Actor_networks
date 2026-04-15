# 🚨 Graph Analysis & Distributed Processing using Python and Hadoop

This project implements **graph analytics and distributed data processing** on real-world datasets using:

- 🧠 Python (Graph Analysis & Visualization)
- ⚡ Hadoop MapReduce (Scalable Graph Processing)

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

![Career Distribution](results/career_distribution.png)

- 🌐 66% actors have international careers  
- 🏠 34% actors are primarily domestic  
- Indicates strong global collaboration trends  

---

### 🎭 Genre Distribution Among Top Co-Actors

![Genre Distribution](results/genre_distribution.png)

- 🎬 Drama (50) and Thriller (49) dominate  
- 💥 Action, Comedy, Romance are highly frequent  
- 📉 Niche genres have minimal presence  

---

## 🗺️ Visualization Features

- Interactive Plotly Map  
- Region-based color encoding:
  - 🔴 Region 1  
  - 🔵 Region 2  
  - 🟢 Region 3  
- 🎯 Epicenters highlighted distinctly  
- 🔍 Zoom, hover, and filtering enabled  


---

## ⚙️ Tech Stack

- 🐍 Python (NetworkX, Pandas, NumPy)  
- 📊 Plotly (Visualization)  
- ⚡ Hadoop MapReduce (Java)  
- 🗂️ HDFS (Distributed Storage)  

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
---

## ▶️ How to Run

### 🔹 Task 1 (Python)

pip install -r requirements.txt  
jupyter notebook notebooks/accident_graph_analysis.ipynb  

---

### 🔹 Task 2 (Hadoop MapReduce)

# Compile Java code  
javac -d classes -cp "$(hadoop classpath)" PopularCoActor.java  

# Create JAR file  
jar -cvf popularcoactor.jar -C classes .  

# Run MapReduce job  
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

- 📊 Advanced graph analytics  
- ⚡ Distributed computing using Hadoop  
- 🌍 Real-world data insights generation  

---

## 📌 Future Improvements

- Real-time streaming integration  
- Web-based dashboard deployment  
- Graph Neural Networks (GNNs)  



