class Solution {
    public int numUniqueEmails(String[] emails) {
        HashSet<String> store = new HashSet<>();
        for(int i = 0; i < emails.length; i++){
            String email = emails[i];
            StringBuilder sb = new StringBuilder();
            boolean ignore = false;
            boolean domain = false;
            for(int j = 0; j < email.length(); j++){
                char ch = email.charAt(j);
                if(ch == '@'){
                    domain = true;
                    ignore = false;
                    sb.append(ch);

                }else if (domain) {
                    sb.append(ch);
                }
                else if (ignore){
                    continue;
                }else if(ch == '+'){
                    ignore = true;
                }else if(ch == '.'){
                    continue;
                }else{
                    sb.append(ch);
                }
            }
            store.add(sb.toString());
        }
        return store.size();
    }
}