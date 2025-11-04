Feature: RedBus Bus Booking

  @Searching
  Scenario Outline: Verify that user can search buses successfully
    Given user launches the RedBus application
    When I read data from Excel using "<rownum>"
    Then bus search results should be displayed

  Examples:
    | rownum |
    | 0      |
    | 1      |
    | 2      |

  @WomenBooking
  Scenario Outline: Verify that user can search buses with women-only booking option
    Given user launches the RedBus application
    When I read data from Excel using "<rownum>"
    And user switches to booking for women
    Then bus search results should be displayed

  Examples:
    | rownum |
    | 0      |
    
    
 @Filters   
Scenario Outline: Verify that user can search buses and apply AC & Sleeper filters
  Given user launches the RedBus application
  When I read data from Excel using "<rownum>"
  And user applies AC and Sleeper filters
  Then bus search results should be displayed

Examples:
  | rownum |
  | 0      |
  | 1      |

  
  
