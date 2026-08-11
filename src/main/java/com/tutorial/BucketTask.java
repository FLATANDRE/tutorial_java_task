package com.tutorial;

import org.apache.airflow.sdk.*;

public class BucketTask implements Task {
    @Override
    public void execute(Context context, Client client) {
        // Fetch Airflow connections natively
        var conn = client.getConnection("my_s3_bucket"); 
        
        // Implement your Java business logic here
        String result = "Data fetched successfully from " + conn.host + ":" + conn.port + " with user " + conn.type;
        
        // Push to XComs
        client.setXCom("fetch_result", result); 
    }
}

