package com.tutorial;

import org.apache.airflow.sdk.*;
import java.util.List;

public class MyBundle implements BundleBuilder {
    
    @Override
    public Iterable<Dag> getDags() {
        var dag = new Dag("my_java_dag");
        dag.addTask("fetch_data_task", BucketTask.class);
        return List.of(dag);
    }

    public static void main(String[] args) {
        Server.create(args).serve(new MyBundle().build());
    }
}
