package com.collectionsFrameworks;

import java.util.HashMap;
import java.util.Map;
import java.util.Map.Entry;
import java.util.Set;

public class MapDAy83 {

	public static void main(String[] args) {
		Map<String, String> s= new HashMap<>();
		s.put("AP","andhara pradesh");
		s.put("tg", "telangna");
		s.put("ga","goa");
		s.put("od", "odisha");
		s.put("tg","hyd");
		System.out.println(s.put("od", "bbsr"));
		System.out.println(s.get("td"));
		System.out.println(s.containsKey("ga"));
		System.out.println(s.containsValue("goa"));
		System.out.println(s.keySet());
		System.out.println(s.values());
		System.out.println(s);
		System.out.println("_----------------------");
		
		Set<Entry<String,String>> e= s.entrySet();
		System.out.println(e);
		for(Entry<String, String> Entry:e) {
			System.out.println(Entry.getKey()+"->"+Entry.getKey());
			
		}
		
		

	}

}
