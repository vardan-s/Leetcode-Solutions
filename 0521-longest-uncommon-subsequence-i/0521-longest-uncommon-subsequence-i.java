class Solution {
    public int findLUSlength(String a, String b) {
        int length=-1;
        if(a.equals(b))
        return length;
        else {
            if(b.length()>=a.length())
            length=b.length();
            else
            length=a.length();
        }
        return length;
    }
}