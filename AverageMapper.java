import java.io.IOException;

import org.apache.hadoop.io.IntWritable;
import org.apache.hadoop.io.Text;
import org.apache.hadoop.mapreduce.Mapper;

public class AverageMapper extends Mapper<Object, Text, Text, IntWritable> {

    private final static Text keyText = new Text("avg");

    public void map(Object key, Text value, Context context)
            throws IOException, InterruptedException {

        int number = Integer.parseInt(value.toString());

        context.write(keyText, new IntWritable(number));
    }
}