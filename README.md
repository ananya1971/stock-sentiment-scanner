# Stock Sentiment Scanner

A Java CLI tool that pulls recent company news headlines from the Finnhub API and scores market sentiment using keyword matching. Built using only the Java standard library (`java.net.http`).

## How It Works
1. Prompts for a stock ticker (e.g., `AAPL`, `TSLA`) in a loop until you type `QUIT`.
2. Fetches company news from the past 7 days via Finnhub's REST API.
3. Parses the JSON response and scores headlines against lists of positive and negative financial keywords.
4. Prints the total score and labels the outlook as `BULLISH`, `BEARISH`, or `NEUTRAL`.

## Requirements
- JDK 11 or higher
- Free API key from [Finnhub](https://finnhub.io/)

## Setup & Run

Clone the repo and move into the source folder:
```bash
git clone [https://github.com/ananya1971/stock-sentiment-scanner.git](https://github.com/ananya1971/stock-sentiment-scanner.git)
cd stock-sentiment-scanner/src/main/java

## Roadmap

### MVP (Completed)
- [x] Command-line ticker input prompt
- [x] Automated HTTP request to fetch live financial news via API
- [x] Keyword-matching sentiment scoring engine and terminal summary output

### V2.0+ Features (Scheduled)
- [x] Multi-ticker continuous scanning loop (iterated from batch processing plan)
- [ ] Batch processing for multiple stock tickers simultaneously (e.g., comma-separated input)
- [ ] CSV report export for historical sentiment tracking
- [ ] Enhanced terminal UI styling and color formatting

## Video Walkthrough
[Watch the Project Walkthrough on YouTube](https://www.youtube.com/watch?v=rJMQYWLqqrc)