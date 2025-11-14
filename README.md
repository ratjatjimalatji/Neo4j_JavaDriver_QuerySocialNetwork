## 1. Add dependency to  POM File
Adding the java driver dependency to the pom.xml file allows the Java application to communicate with the active Neo4J instance. 
## 2. Create local instance on Neo4J and populate with data
load persons.csv & follow.csv into the import database. 
### Execute the following commands in NEo4j terminal:
Command to load persons csv: 
LOAD CSV WITH HEADERS FROM 'file:///persons.csv' AS row CREATE (:Person {id: toInteger(row.ID), name: row.name});

Command to load follows csv: LOAD CSV WITH HEADERS FROM 'file:///follows.csv' AS row MATCH (a:Person {name: row.person}), (b:Person {name: row.follows}) CREATE (a)-[:FOLLOWS]->(b);

### Commands to test imports:
Command to test if persons csv was imported correctly: match (n) return (n)

Command to test if follows csv was imported correctly: MATCH p=()-[]->() RETURN p;


## 3. Connect to local instance
Reminder: The CYPHER queries will execute the active local instance

## 4. code

## 5. Output 
<img width="975" height="454" alt="image" src="https://github.com/user-attachments/assets/80e63b3a-4d8a-4f36-826b-896c0c9e9e86" />


<img width="974" height="449" alt="image" src="https://github.com/user-attachments/assets/af1e3b1e-20a8-403a-8dfe-5bf0c0707b94" />


<img width="972" height="450" alt="image" src="https://github.com/user-attachments/assets/bb346e78-4302-44a5-a3ce-db22c176f934" />


<img width="973" height="451" alt="image" src="https://github.com/user-attachments/assets/a52ca6aa-b5c3-4fed-b358-b10efa7f4170" />
