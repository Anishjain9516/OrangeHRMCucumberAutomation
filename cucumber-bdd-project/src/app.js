// This file initializes the application and sets up the necessary configuration for running Cucumber tests.

const { setWorldConstructor } = require('@cucumber/cucumber');

class CustomWorld {
  constructor() {
    // Initialize any global variables or setup needed for tests
  }
}

setWorldConstructor(CustomWorld);

// Export any necessary functions or configurations for the application
module.exports = {
  // Add any exports needed for the application
};