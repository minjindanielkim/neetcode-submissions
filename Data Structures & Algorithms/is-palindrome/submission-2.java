class Solution {
  public boolean isPalindrome(String s) {
    StringBuilder sb = new StringBuilder();
    for(char c : s.toCharArray()) {
      if(Character.isLetterOrDigit(c)) {
        sb.append(Character.toLowerCase(c));
      }
    }
    int left = 0;
    int right = sb.length()-1;
    boolean flag = true;
    while(right >= 0 && left <= sb.length()-1) {
      if(sb.charAt(left) != sb.charAt(right)) {
        return false;
      } 
      left++;
      right--;
    }
    return true;
  }
}
