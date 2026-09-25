import java.util.List;

class Solution { 
    public int countMatches(List<List<String>> items, String ruleKey, String ruleValue) { 
        int count = 0; 
        
        for (int i = 0; i < items.size(); i++) { 
            if (ruleKey.equals("type") && items.get(i).get(0).equals(ruleValue)) { 
                count++; 
            } else if (ruleKey.equals("color") && items.get(i).get(1).equals(ruleValue)) { 
                count++; 
            } else if (ruleKey.equals("name") && items.get(i).get(2).equals(ruleValue)) { 
                count++; 
            } 
        } 
        
        return count; 
    } 
}


/*optimized

class Solution { 
    public int countMatches(List<List<String>> items, String ruleKey, String ruleValue) { 
        int count = 0; 
        
        // 1. Identify the column index ONCE up front
        int index = 0; 
        if (ruleKey.equals("color")) {
            index = 1;
        } else if (ruleKey.equals("name")) {
            index = 2;
        }
        
        // 2. The loop runs faster because it only checks the value
        for (List<String> item : items) { 
            if (item.get(index).equals(ruleValue)) { 
                count++; 
            } 
        } 
        
        return count; 
    } 
}
*/