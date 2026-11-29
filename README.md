# Stock Sentiment Scanner

A Java CLI tool that pulls recent company news headlines from the Finnhub API and scores market sentiment using keyword matching. Built using only the Java standard library ('java.net.http').

## The Problem
When you're trying to figure out how the market feels about a stock, reading through dozens of news articles takes forever. I built this tool to automate that process—it grabs the last week of headlines for any ticker and gives you a quick, objective sentiment score right in your terminal.

## How It Works
1. Prompts you for a stock ticker (like 'AAPL' or 'TSLA') in a loop until you type 'QUIT'.
2. Pulls company news from the past 7 days using Finnhub's REST API.
3. Parses the raw JSON with regex and checks the headlines against lists of positive and negative financial keywords.
4. Prints out the total score and gives the stock a 'BULLISH', 'BEARISH', or 'NEUTRAL' label.

![System Diagram](system-diagram.png)

## Tech Stack
* **Language:** Java (JDK 11 or higher)
* **Libraries:** Java Standard Library ('java.net.http', 'java.time', 'java.util.regex', 'java.util.Scanner')
* **External APIs:** Finnhub Stock API (you'll need a free API key from [Finnhub](https://finnhub.io/))
* **Data Storage:** None (runs completely stateless in the CLI)

## Setup & Run

Clone the repo, set your API key, and run the program:

```bash
# 1. Clone and enter the source directory
git clone [https://github.com/ananya1971/stock-sentiment-scanner.git](https://github.com/ananya1971/stock-sentiment-scanner.git)
cd stock-sentiment-scanner/src/main/java

# 2. Set your Finnhub API key
# On Windows (PowerShell):
$Env:FINNHUB_API_KEY="your_api_key_here"
# On Mac/Linux (Bash/Zsh):
# export FINNHUB_API_KEY="your_api_key_here"

# 3. Compile and run
javac Main.java
java Main
```

### Example Input & Output
```text
Enter stock ticker (or type QUIT to exit): AAPL
Fetching live news headlines for AAPL...
Analyzed 15 recent headlines.

--- Sentiment Analysis Report for AAPL ---
Aggregate Score: 23
Market Rating: BULLISH

Enter stock ticker (or type QUIT to exit): QUIT
Exiting Stock Sentiment Scanner. Goodbye!
```

## Roadmap

### MVP (Completed)
- [x] Command-line ticker input prompt
- [x] Automated HTTP request to pull live financial news from Finnhub
- [x] Keyword-matching sentiment scoring engine and terminal summary output

### V2.0+ Features (Scheduled)
- [x] Multi-ticker continuous scanning loop (pivoted from the original batch-processing idea)
- [ ] Batch processing for multiple stock tickers at once (e.g., comma-separated input)
- [ ] CSV report export to track sentiment over time
- [ ] Cleaner terminal UI styling and color formatting

## Demo
[Watch the Project Walkthrough on YouTube](https://www.youtube.com/watch?v=rJMQYWLqqrc)