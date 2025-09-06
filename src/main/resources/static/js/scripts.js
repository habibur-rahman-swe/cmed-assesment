// This file contains JavaScript code for interactivity and functionality, utilizing Bootstrap's components.

document.addEventListener('DOMContentLoaded', function () {
    // Session timeout warning
    const timeout = 900000; 
    const warningTime = 840000; 

    setTimeout(() => {
        alert("Your session will expire in 1 minute. Please save your work.");
    }, warningTime);

    setTimeout(() => {
        window.location.href = "/login?timeout";
    }, timeout);

    // Add any additional JavaScript functionality here
});