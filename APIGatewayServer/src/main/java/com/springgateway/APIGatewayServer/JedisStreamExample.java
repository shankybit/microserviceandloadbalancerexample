package com.springgateway.APIGatewayServer;//package com.APIgateway.microserviceAPI;
//
//import org.springframework.beans.factory.annotation.Autowired;
//import org.springframework.data.redis.connection.RedisConnectionFactory;
//import org.springframework.data.redis.core.RedisTemplate;
//import org.springframework.data.redis.serializer.StringRedisSerializer;
//import redis.clients.jedis.JedisPooled;
//import redis.clients.jedis.StreamEntryID;
//import redis.clients.jedis.params.XAddParams;
//import redis.clients.jedis.params.XReadGroupParams;
//import redis.clients.jedis.resps.StreamEntry;
//
//import java.util.List;
//import java.util.Map;
//
//public class JedisStreamExample {
//
//
////    private RedisTemplate redisTemplate = new RedisTemplate<String, Object>();
////    private RedisTemplate redisTemplateString = new RedisTemplate<String, String>();
////
////    @Autowired
////    public JedisStreamExample(RedisTemplate redisTemplate, RedisTemplate redisTemplateString){
////        this.redisTemplate = redisTemplate;
////        this.redisTemplateString = redisTemplateString;
////    }
//
//    public static RedisTemplate<String, String> redisTemplateString(
//            RedisConnectionFactory redisConnectionFactory){
//        RedisTemplate<String, String> template = new RedisTemplate<>();
//        template.setConnectionFactory(redisConnectionFactory);
//        template.setKeySerializer(new StringRedisSerializer());
//        template.setValueSerializer(new StringRedisSerializer());
//        return template;
//    }
//
//    public static void main(String[] args) {
//
//        try (JedisPooled jedis = new JedisPooled("localhost", 6379)) {
//            String streamKey = "events:stream";
//            String groupName = "analytics-group";
//            String consumerName = "worker-1";
//
//            // 1. Produce a message (XADD)
//            Map<String, String> eventData = Map.of("userId", "42", "action", "login");
//            StreamEntryID id = jedis.xadd(streamKey, XAddParams.xAddParams(), eventData);
//            System.out.println("Published ID: " + id);
//
//            // 2. Create Consumer Group (MKSTREAM creates the stream if missing)
//            try {
//                jedis.xgroupCreate(streamKey, groupName, StreamEntryID.XGROUP_LAST_ENTRY, true);
//            } catch (Exception ignored) {}
//
//            Map<String, StreamEntryID> streams = Map.of(streamKey, StreamEntryID.XREADGROUP_UNDELIVERED_ENTRY);
//            List<Map.Entry<String, List<StreamEntry>>> results = jedis.xreadGroup(
//                    groupName,
//                    consumerName,
//                    XReadGroupParams.xReadGroupParams().count(10).block(2000),
//                    streams
//            );
//
//            // 4. Process and Acknowledge (XACK)
//            if (results != null) {
//                for (Map.Entry<String, List<StreamEntry>> stream : results) {
//                    for (StreamEntry entry : stream.getValue()) {
//                        System.out.println("Processed: " + entry.getFields());
//
//                        jedis.xack(streamKey, groupName, entry.getID());
//
//                    }
//                }
//            }
//        }
//    }
//}
