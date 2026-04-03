package com.energytrack.model;

/**
 * Represents how often a household appliance is used.
 *
 * ALWAYS_ON  - Runs 24/7 (e.g., fridge, Wi-Fi router, security camera)
 * DAILY      - Used every day for a set number of hours (e.g., AC, TV)
 * WEEKLY     - Used a set number of times per week (e.g., washing machine)
 * MONTHLY    - Used a set number of times per month (e.g., oven, iron)
 */
public enum UsageCategory {
    ALWAYS_ON,
    DAILY,
    WEEKLY,
    MONTHLY
}
