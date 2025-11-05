package com.mycompany.neo4jjava_socialnetwork;

import org.neo4j.driver.AuthTokens;
import org.neo4j.driver.GraphDatabase;
import org.neo4j.driver.Driver;
import java.util.Map;
import java.util.concurrent.TimeUnit;
import static org.neo4j.driver.GraphDatabase.driver;
import org.neo4j.driver.QueryConfig;

public class mainJFrame extends javax.swing.JFrame {

   private Driver driver;
   
    public mainJFrame() {
        initComponents();
        
        // Connection details
        final String dbUri = "neo4j://localhost";
        final String dbUser = "neo4j";
        final String dbPassword = "12345678";

        // Initialize the class field 'driver'
        try {
            this.driver = GraphDatabase.driver(dbUri, AuthTokens.basic(dbUser, dbPassword));
            this.driver.verifyConnectivity();
            System.out.println("Connection established.");
        } catch (Exception e) {
            System.err.println("Error establishing Neo4j connection: " + e.getMessage());
        }
    }
    @SuppressWarnings("unchecked")

    // <editor-fold defaultstate="collapsed" desc="Generated Code">//GEN-BEGIN:initComponents
    private void initComponents() {

        jButton1 = new javax.swing.JButton();
        jButton2 = new javax.swing.JButton();
        jButton3 = new javax.swing.JButton();
        jScrollPane1 = new javax.swing.JScrollPane();
        jTextArea1 = new javax.swing.JTextArea();
        jLabel2 = new javax.swing.JLabel();
        jLabel3 = new javax.swing.JLabel();
        jLabel4 = new javax.swing.JLabel();
        jLabel1 = new javax.swing.JLabel();
        jLabel5 = new javax.swing.JLabel();
        jLabel6 = new javax.swing.JLabel();

        setDefaultCloseOperation(javax.swing.WindowConstants.EXIT_ON_CLOSE);

        jButton1.setBackground(new java.awt.Color(0, 153, 255));
        jButton1.setFont(new java.awt.Font("Segoe UI", 1, 14)); // NOI18N
        jButton1.setText("Count users in network");
        jButton1.addActionListener(new java.awt.event.ActionListener() {
            public void actionPerformed(java.awt.event.ActionEvent evt) {
                jButton1ActionPerformed(evt);
            }
        });

        jButton2.setBackground(new java.awt.Color(0, 153, 255));
        jButton2.setFont(new java.awt.Font("Segoe UI", 1, 14)); // NOI18N
        jButton2.setText("User following count");
        jButton2.setToolTipText("");
        jButton2.addActionListener(new java.awt.event.ActionListener() {
            public void actionPerformed(java.awt.event.ActionEvent evt) {
                jButton2ActionPerformed(evt);
            }
        });

        jButton3.setBackground(new java.awt.Color(0, 153, 255));
        jButton3.setFont(new java.awt.Font("Segoe UI", 1, 14)); // NOI18N
        jButton3.setText("User follow chain");
        jButton3.addActionListener(new java.awt.event.ActionListener() {
            public void actionPerformed(java.awt.event.ActionEvent evt) {
                jButton3ActionPerformed(evt);
            }
        });

        jTextArea1.setColumns(20);
        jTextArea1.setRows(5);
        jScrollPane1.setViewportView(jTextArea1);

        jLabel2.setText("Shows the handles of person A, who ");

        jLabel3.setText("Shows first 100 people and the number of ");

        jLabel4.setText("Shows the number of nodes in the network");

        jLabel1.setFont(new java.awt.Font("Segoe UI", 1, 24)); // NOI18N
        jLabel1.setText("Neo4J JavaDriver to evaluate a social network");

        jLabel5.setText("follows person B, who follows person C");

        jLabel6.setText("people they follow");

        javax.swing.GroupLayout layout = new javax.swing.GroupLayout(getContentPane());
        getContentPane().setLayout(layout);
        layout.setHorizontalGroup(
            layout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING)
            .addGroup(layout.createSequentialGroup()
                .addGap(35, 35, 35)
                .addGroup(layout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING)
                    .addComponent(jButton1, javax.swing.GroupLayout.PREFERRED_SIZE, 226, javax.swing.GroupLayout.PREFERRED_SIZE)
                    .addComponent(jLabel4)
                    .addGroup(layout.createParallelGroup(javax.swing.GroupLayout.Alignment.TRAILING, false)
                        .addComponent(jLabel3, javax.swing.GroupLayout.DEFAULT_SIZE, javax.swing.GroupLayout.DEFAULT_SIZE, Short.MAX_VALUE)
                        .addComponent(jButton2, javax.swing.GroupLayout.DEFAULT_SIZE, javax.swing.GroupLayout.DEFAULT_SIZE, Short.MAX_VALUE)
                        .addComponent(jButton3, javax.swing.GroupLayout.DEFAULT_SIZE, javax.swing.GroupLayout.DEFAULT_SIZE, Short.MAX_VALUE))
                    .addComponent(jLabel5)
                    .addComponent(jLabel2)
                    .addComponent(jLabel6))
                .addPreferredGap(javax.swing.LayoutStyle.ComponentPlacement.RELATED, 60, Short.MAX_VALUE)
                .addComponent(jScrollPane1, javax.swing.GroupLayout.PREFERRED_SIZE, 593, javax.swing.GroupLayout.PREFERRED_SIZE)
                .addGap(43, 43, 43))
            .addGroup(javax.swing.GroupLayout.Alignment.TRAILING, layout.createSequentialGroup()
                .addContainerGap(javax.swing.GroupLayout.DEFAULT_SIZE, Short.MAX_VALUE)
                .addComponent(jLabel1)
                .addGap(183, 183, 183))
        );
        layout.setVerticalGroup(
            layout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING)
            .addGroup(javax.swing.GroupLayout.Alignment.TRAILING, layout.createSequentialGroup()
                .addContainerGap(12, Short.MAX_VALUE)
                .addComponent(jLabel1)
                .addPreferredGap(javax.swing.LayoutStyle.ComponentPlacement.UNRELATED)
                .addGroup(layout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING)
                    .addGroup(layout.createSequentialGroup()
                        .addComponent(jScrollPane1, javax.swing.GroupLayout.PREFERRED_SIZE, 351, javax.swing.GroupLayout.PREFERRED_SIZE)
                        .addGap(16, 16, 16))
                    .addGroup(javax.swing.GroupLayout.Alignment.TRAILING, layout.createSequentialGroup()
                        .addComponent(jButton1)
                        .addPreferredGap(javax.swing.LayoutStyle.ComponentPlacement.RELATED)
                        .addComponent(jLabel4)
                        .addGap(77, 77, 77)
                        .addComponent(jButton2)
                        .addPreferredGap(javax.swing.LayoutStyle.ComponentPlacement.RELATED)
                        .addComponent(jLabel3)
                        .addPreferredGap(javax.swing.LayoutStyle.ComponentPlacement.RELATED)
                        .addComponent(jLabel6)
                        .addGap(57, 57, 57)
                        .addComponent(jButton3)
                        .addPreferredGap(javax.swing.LayoutStyle.ComponentPlacement.RELATED)
                        .addComponent(jLabel2)
                        .addPreferredGap(javax.swing.LayoutStyle.ComponentPlacement.RELATED)
                        .addComponent(jLabel5)
                        .addGap(31, 31, 31))))
        );

        pack();
    }// </editor-fold>//GEN-END:initComponents

    private void jButton1ActionPerformed(java.awt.event.ActionEvent evt) {//GEN-FIRST:event_jButton1ActionPerformed
        //Display nodes in network
try (var session = driver.session(
        org.neo4j.driver.SessionConfig.forDatabase("neo4j"))) { //Connect to the default Neo4J database
    var result = session.run("MATCH (a) RETURN count(a) AS count");
    if (result.hasNext()) {
        int count = result.single().get("count").asInt();
        jTextArea1.setText("Number of nodes in database: " + count);
    }
}
    }//GEN-LAST:event_jButton1ActionPerformed

    private void jButton3ActionPerformed(java.awt.event.ActionEvent evt) {//GEN-FIRST:event_jButton3ActionPerformed
        //Show follow chain (A)->(B)->(C)
    
    //Cypher query
    String query = """
        MATCH (p1:Person)-[:FOLLOWS]->(p2:Person)-[:FOLLOWS]->(p3:Person) 
        RETURN p1.name AS person1, p2.name AS person2, p3.name AS person3
        """;

    jTextArea1.setText(""); 
    
    // try-with-resources to ensure the session is automatically closed
    try (var session = driver.session(
            org.neo4j.driver.SessionConfig.forDatabase("neo4j"))) {

        var result = session.run(query);
        
        StringBuilder output = new StringBuilder();
        output.append("Follow chain relationships: \n\n");

        // Iterate through all records returned by the query
        while (result.hasNext()) {
            var record = result.next();
            
            // Retrieve the values using the aliases defined in the RETURN clause
            String person1Name = record.get("person1").asString();
            String person2Name = record.get("person2").asString();
            String person3Name = record.get("person3").asString();

            // Format the output string
            output.append(String.format("Path: %-27s\t-> %-27s\t-> %-27s%n", 
                person1Name, person2Name, person3Name));
        }
        
        // Check if any results were found
        if (output.length() == 0 || output.toString().endsWith("----------------------------------------------------------\n")) {
             jTextArea1.setText("No triple-follows relationships found in the database.");
        } else {
             // Display the aggregated results in the JTextArea
             jTextArea1.setText(output.toString());
        }

    } catch (Exception e) {
        jTextArea1.setText("An error occurred while querying the database: " + e.getMessage());
        System.err.println("Query Error: " + e);
    }
    }//GEN-LAST:event_jButton3ActionPerformed

    private void jButton2ActionPerformed(java.awt.event.ActionEvent evt) {//GEN-FIRST:event_jButton2ActionPerformed
        // Return the number of people a person follows
       if (driver == null) {
        jTextArea1.setText("Database driver is not initialized. Cannot execute query.");
        return;
    }

    // Cypher Query:
    // 1. MATCH: Find all Person nodes with outgoing FOLLOWS relationships.
    // 2. RETURN: Return the person's name and the count of their relationships.
    // 3. ORDER BY: Sort by the count in descending order (highest count first).
    // 4. LIMIT: Only return the top 100 results.
    String query = """
        MATCH (p:Person)-[:FOLLOWS]->(other:Person)
        RETURN p.name AS personName, count(other) AS followCount
        ORDER BY followCount DESC
        LIMIT 100
        """;

    jTextArea1.setText(""); 

    try (var session = driver.session(
            org.neo4j.driver.SessionConfig.forDatabase("neo4j"))) {

        var result = session.run(query);
        
        StringBuilder output = new StringBuilder();
        output.append("Top 100 People by Follower Count:\n\n");


        int rank = 1;
        // Iterate through the top 100 records
        while (result.hasNext()) {
            var record = result.next();
            
            // Retrieve the name (String) and the count (Long, then convert to int/String)
            String personName = record.get("personName").asString();
            long followCount = record.get("followCount").asLong();

            // Format the output string
            output.append(String.format("%d. %-5s follows %d people %n", // d - digit that shows index, 
                rank++, personName, followCount));
        }
        
        // If no results were found (highly unlikely if data exists, but good practice)
        if (rank == 1) {
             jTextArea1.setText("No people or FOLLOWS relationships found.");
        } else {
             // Display the aggregated results in the JTextArea
             jTextArea1.setText(output.toString());
        }

    } catch (Exception e) {
        jTextArea1.setText("An error occurred while querying the database: " + e.getMessage());
        System.err.println("Query Error: " + e);
    }
    }//GEN-LAST:event_jButton2ActionPerformed
  
    public static void main(String args[]) {
        java.awt.EventQueue.invokeLater(new Runnable() {
            public void run() {
                new mainJFrame().setVisible(true);
            }
        });
    }

    // Variables declaration - do not modify//GEN-BEGIN:variables
    private javax.swing.JButton jButton1;
    private javax.swing.JButton jButton2;
    private javax.swing.JButton jButton3;
    private javax.swing.JLabel jLabel1;
    private javax.swing.JLabel jLabel2;
    private javax.swing.JLabel jLabel3;
    private javax.swing.JLabel jLabel4;
    private javax.swing.JLabel jLabel5;
    private javax.swing.JLabel jLabel6;
    private javax.swing.JScrollPane jScrollPane1;
    private javax.swing.JTextArea jTextArea1;
    // End of variables declaration//GEN-END:variables
}
