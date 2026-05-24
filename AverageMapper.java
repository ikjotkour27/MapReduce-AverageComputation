import java.io.IOException;

import org.apache.hadoop.io.IntWritable;
import org.apache.hadoop.io.Text;
import org.apache.hadoop.mapreduce.Mapper;

public class AverageMapper extends Mapper<Object, Text, Text, IntWritable> {

    private final static Text resultKey = new Text("Average");

    public void map(Object key, Text value, Context context)
            throws IOException, InterruptedException {

        String line = value.toString();

        // Skip header row
        if (line.startsWith("\"gender\"")) {
            return;
        }

        String[] fields = line.split(",");

        try {
            // math score column index = 5
            int mathScore = Integer.parseInt(fields[5].replace("\"", "").trim());

            context.write(resultKey, new IntWritable(mathScore));

        } catch (Exception e) {
            // Ignore invalid rows
        }
    }
}