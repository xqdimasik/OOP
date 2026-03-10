package org.example.util;
import org.example.model.GeoPoint;
import java.io.File;
import java.io.*;
import java.util.List;
import java.util.Map;
import com.fasterxml.jackson.databind.ObjectMapper;
import com.fasterxml.jackson.databind.JsonNode;
import java.util.HashMap;
import java.util.Iterator;
import java.util.ArrayList;

public class StateLoader {
    public static Map<String, List<GeoPoint>> loadStates(String filename){
        ObjectMapper mapper = new ObjectMapper();
        Map<String, List<GeoPoint>> states = new HashMap<>();
        try{
        JsonNode root = mapper.readTree(new File(filename));
        Iterator<Map.Entry<String, JsonNode>> fields = root.fields();
        while(fields.hasNext()){
            Map.Entry<String, JsonNode> entry = fields.next();
            String StateCode = entry.getKey();
            List<GeoPoint> points = new ArrayList<>();

            for (JsonNode poligon : entry.getValue()){
                for(JsonNode ring : poligon){
                    for(JsonNode point : ring){
                        if(point.get(0) != null && point.get(1) != null) {
                            double lon = point.get(0).asDouble();
                            double lat = point.get(1).asDouble();
                            points.add(new GeoPoint(lat, lon));
                        }else{break;}
                    }
                }
            }
            states.put(StateCode, points);
        }
        }catch(IOException e){
            e.printStackTrace();
        }
        return states;
    }
}
