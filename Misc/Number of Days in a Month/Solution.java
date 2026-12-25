/*
Given a year year and a month month, return the number of days of that month.

Example 1:
Input: year = 1992, month = 7
Output: 31

Example 2:
Input: year = 2000, month = 2
Output: 29

Example 3:
Input: year = 1900, month = 2
Output: 28
 
Constraints:
1583 <= year <= 2100
1 <= month <= 12
*/

class Solution {
  int[] DAYS_BY_MONTH = {-1, 31, -1, 31, 30, 31, 30, 31, 31, 30, 31, 30, 31};
  
  public int numberOfDays(int year, int month) {
    if (month == 2) return isLeap(year) ? 29 : 28;
    return DAYS_BY_MONTH[month];
  }

  private boolean isLeap(int y) {
    if (y % 4 != 0) return false;
    if (y % 100 == 0 && y % 400 != 0) return false;
    return true;
  }
}