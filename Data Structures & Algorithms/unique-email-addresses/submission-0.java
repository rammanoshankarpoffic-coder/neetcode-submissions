class Solution {
    public int numUniqueEmails(String[] emails) {
        HashSet<String> set = new HashSet<>();
        for(String email : emails){
            int atIndex = email.indexOf('@');
            String local = email.substring(0,atIndex);
            String domain = email.substring(atIndex);

            int plusidx = local.indexOf('+');
            if(plusidx != -1){
                local = local.substring(0,plusidx);
            }

            local = local.replace(".","");

            set.add(local+domain);
        }
        return set.size();
        
    }
}