import java.util.*;

public static List<List<String>> groupAnagramsUsingHashMap(List<String> words)
{
    //["oy","foo", "flop","yo","oof","lpof"] ==> [["oy","yo"],["foo","oof"],["flop","lpof"]];
    HashMap<List<List<String>> map = new HashMap<>();

    for(string word : words)
    {
        char[] charArray = word.toCharArray();
        Arrays.sort(charArray);
        String sortedString = new String(charArray); //strings are immmutable in Java

        if(map.containsKey(sortedString))
        {
            map.get(sortedString).add(word);
        }
        else
        {
            map.put(sortedString, new ArrayList<String>(Arrays.asList(word)));
        }
    }
    return new ArrayList<>(map.values());
}

TC - O(N * klogk)