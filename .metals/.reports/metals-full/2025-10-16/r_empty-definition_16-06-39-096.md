error id: file://<WORKSPACE>/job.scala:`<none>`.
file://<WORKSPACE>/job.scala
empty definition using pc, found symbol in pc: `<none>`.
empty definition using semanticdb
empty definition using fallback
non-local guesses:

offset: 350
uri: file://<WORKSPACE>/job.scala
text:
```scala
// Databricks notebook source
import java.sql.{Connection, DriverManager, ResultSet}

// Define the JDBC URL and connection properties
val jdbcUrl = "jdbc:postgresql://pgsql-we-tst-air-01-dev-ds-1a-payment.postgres.database.azure.com:5432/payment01"
val connectionProperties = new java.util.Properties()
val jdbcPropsUsername = dbutils.secrets.get(sc@@ope="app-keyvault-secrets",key="pgsql-QCP-robotic-username")
val jdbcPropsPassword = dbutils.secrets.get(scope="app-keyvault-secrets",key="pgsql-QCP-robotic-password")
connectionProperties.put("user", jdbcPropsUsername)
connectionProperties.put("password", jdbcPropsPassword)
connectionProperties.put("sslmode", "require")

// Load the PostgreSQL driver
Class.forName("org.postgresql.Driver")

// COMMAND ----------

import java.sql.{Connection, DriverManager, ResultSet, ResultSetMetaData}

def executeQuery(jdbcUrl: String, connectionProperties: java.util.Properties, query: String): Unit = {
  // Establish the connection
  val connection: Connection = DriverManager.getConnection(jdbcUrl, connectionProperties)
  
  try {
    // Create a statement object
    val statement = connection.createStatement()
    
    // Execute the query
    val resultSet: ResultSet = statement.executeQuery(query)
    
    // Get metadata to retrieve column names
    val metaData: ResultSetMetaData = resultSet.getMetaData
    val columnCount: Int = metaData.getColumnCount
    
    // Print column names
    for (i <- 1 to columnCount) {
      print(metaData.getColumnName(i) + "\t")
    }
    println()
    
    // Iterate through the result set and print the results
    while (resultSet.next()) {
      for (i <- 1 to columnCount) {
        print(resultSet.getString(i) + "\t")
      }
      println()
    }
    
    // Close the result set and statement
    resultSet.close()
    statement.close()
  } finally {
    // Close the connection
    connection.close()
  }
}

// COMMAND ----------

import java.sql.{Connection, DriverManager, Statement}

def executeQueryAndReturnResult(jdbcUrl: String, connectionProperties: java.util.Properties, query: String): ResultSet = {
  val connection: Connection = DriverManager.getConnection(jdbcUrl, connectionProperties)
  val statement: Statement = connection.createStatement()
  statement.executeQuery(query)
}

// COMMAND ----------

import java.sql.{Connection, DriverManager, Statement}

def executeCommand(jdbcUrl: String, connectionProperties: java.util.Properties, command: String): Unit = {
  // Establish the connection
  val connection: Connection = DriverManager.getConnection(jdbcUrl, connectionProperties)
  
  try {
    // Create a statement object
    val statement: Statement = connection.createStatement()
    
    // Execute the command
    statement.execute(command)
    println("Command executed successfully.")
    
    // Close the statement
    statement.close()
  } catch {
    case e: Exception => e.printStackTrace()
  } finally {
    // Close the connection
    connection.close()
  }
}

// COMMAND ----------

val query = """
SELECT table_schema, table_name, table_type
FROM information_schema.tables
WHERE table_schema NOT IN ('information_schema', 'pg_catalog')
ORDER BY table_schema, table_name;
"""

executeQuery(jdbcUrl, connectionProperties, query)

// COMMAND ----------

val command = """
DROP VIEW IF EXISTS fxbox_aggregations_qcp.pbi_fx_box_master_vw
"""

executeCommand(jdbcUrl, connectionProperties, command)

// COMMAND ----------

val command = """
DROP TABLE IF EXISTS fxbox_aggregations_qcp.pbi_fx_box_master
"""

executeCommand(jdbcUrl, connectionProperties, command)

// COMMAND ----------

val command = """
CREATE TABLE IF NOT EXISTS fxbox_aggregations_qcp.pbi_fx_box_master (
  transaction_type VARCHAR,
  action VARCHAR,
  step VARCHAR,
  status VARCHAR,
  trigger VARCHAR,
  currency_conversion_offer_type VARCHAR,
  merchant_code VARCHAR,
  country_code VARCHAR,
  vendor_code VARCHAR,
  optin VARCHAR,
  currency_conversion_rate VARCHAR,
  currency_conversion_margin VARCHAR,
  original_currency VARCHAR,
  selected_currency VARCHAR,
  amount DECIMAL(15,3),
  usd_amount DECIMAL(15,2),
  eur_amount DECIMAL(15,2),
  amount_in_eur VARCHAR,
  amount_in_usd VARCHAR,
  document_fx_profit_amount_in_merchant_preferred_currency VARCHAR,
  document_fx_profit_amount_in_eur VARCHAR,
  document_fx_profit_amount_in_usd VARCHAR,
  merchant_preferred_currency VARCHAR,
  amount_in_merchant_preferred_currency VARCHAR,
  amount_in_payment_requestor_preferred_currency VARCHAR,
  payment_requestor_preferred_currency VARCHAR,
  recloc VARCHAR,
  client_reference_id VARCHAR,
  document_number VARCHAR,
  document_type VARCHAR,
  pri VARCHAR,
  office_id VARCHAR,
  yyyymmdd INT,
  year INT,
  month INT,
  day INT,
  timestamp TIMESTAMPTZ NOT NULL
);
"""

executeCommand(jdbcUrl, connectionProperties, command)

// COMMAND ----------

// SQL command to create a hypertable from an existing PostgreSQL table
/*val command = """
SELECT create_hypertable('pbi_fx_box_master', by_range('Timestamp'), migrate_data => true);
"""

executeCommand(jdbcUrl, connectionProperties, command)*/

// COMMAND ----------

// MAGIC %sql
// MAGIC CREATE TABLE if not exists hive_metastore.default.pbi_fx_box_app_events_with_timestamp (
// MAGIC TransactionType STRING, 
// MAGIC Action STRING, 
// MAGIC Step STRING, 
// MAGIC Status STRING, 
// MAGIC Trigger STRING,
// MAGIC CurrencyConversionOfferType STRING,
// MAGIC MerchantCode STRING,
// MAGIC CountryCode STRING, 
// MAGIC VendorCode STRING,
// MAGIC Optin STRING,
// MAGIC CurrencyConversionRate STRING, 
// MAGIC CurrencyConversionMargin STRING,
// MAGIC OriginalCurrency STRING,
// MAGIC SelectedCurrency STRING,
// MAGIC Amount DECIMAL(15,3),
// MAGIC USDAmount DECIMAL(15,2),
// MAGIC EURAmount DECIMAL(15,2),
// MAGIC AmountInEUR STRING,
// MAGIC AmountInUSD STRING,
// MAGIC DocumentFXProfitAmountInMerchantPreferredCurrency STRING,
// MAGIC DocumentFXProfitAmountInEUR STRING,
// MAGIC DocumentFXProfitAmountInUSD STRING,
// MAGIC MerchantPreferredCurrency STRING,
// MAGIC AmountInMerchantPreferredCurrency STRING,
// MAGIC AmountInPaymentRequestorPreferredCurrency STRING,
// MAGIC PaymentRequestorPreferredCurrency STRING,
// MAGIC Recloc STRING,
// MAGIC ClientReferenceId STRING,
// MAGIC Documents ARRAY<STRUCT<Number: STRING, Type: STRING>>,
// MAGIC PRI STRING,
// MAGIC OfficeID STRING,
// MAGIC yyyymmdd INT, 
// MAGIC year INT, 
// MAGIC month INT, 
// MAGIC day INT,
// MAGIC Timestamp TIMESTAMP )
// MAGIC USING PARQUET
// MAGIC PARTITIONED BY (year, month, day, yyyymmdd)
// MAGIC LOCATION 'abfss://red-pdt-payaps@st1awesteuairanatst002.dfs.core.windows.net/output/';

// COMMAND ----------

// MAGIC %sql
// MAGIC MSCK REPAIR TABLE hive_metastore.default.pbi_fx_box_app_events_with_timestamp;

// COMMAND ----------

import com.amadeus.pay.common.util.databricks.DatabricksFileUtil
import java.time.LocalDate
import java.time.format.DateTimeFormatter

val databricksFileUtil = new DatabricksFileUtil()

// Find out what was the latest day processed
val latestDate = databricksFileUtil.getMaxDateFromFileSystem("abfss://red-pdt-payaps@st1awesteuairanatst002.dfs.core.windows.net/output/")

println(s"The latest date is: $latestDate")

val formatter = DateTimeFormatter.ofPattern("yyyyMMdd")

// Parse the latestDate to a LocalDate
val date = LocalDate.parse(latestDate, formatter)

// Subtract three days
val dateMinusThree = date.minusDays(3)

// Format the new date back to a string
val earlierDate = dateMinusThree.format(formatter)

println(s"The earlier date is: $earlierDate")

// COMMAND ----------

import org.apache.spark.sql.functions._

// Read from the source table
var fx_box_app_events_df = spark.read.table("pbi_fx_box_app_events_with_timestamp")
  .filter(col("yyyymmdd") >= earlierDate && col("yyyymmdd") < latestDate)

// Add DocumentNumber and DocumentType columns, then drop the Documents column
fx_box_app_events_df = fx_box_app_events_df
  .withColumn("document_number", col("Documents.Number"))
  .withColumn("document_type", col("Documents.Type"))
  .drop("Documents")

// Rename columns to match the new convention
fx_box_app_events_df = fx_box_app_events_df
  .withColumnRenamed("TransactionType", "transaction_type")
  .withColumnRenamed("Action", "action")
  .withColumnRenamed("Step", "step")
  .withColumnRenamed("Status", "status")
  .withColumnRenamed("Trigger", "trigger")
  .withColumnRenamed("CurrencyConversionOfferType", "currency_conversion_offer_type")
  .withColumnRenamed("MerchantCode", "merchant_code")
  .withColumnRenamed("CountryCode", "country_code")
  .withColumnRenamed("VendorCode", "vendor_code")
  .withColumnRenamed("Optin", "optin")
  .withColumnRenamed("CurrencyConversionRate", "currency_conversion_rate")
  .withColumnRenamed("CurrencyConversionMargin", "currency_conversion_margin")
  .withColumnRenamed("OriginalCurrency", "original_currency")
  .withColumnRenamed("SelectedCurrency", "selected_currency")
  .withColumnRenamed("Amount", "amount")
  .withColumnRenamed("USDAmount", "usd_amount")
  .withColumnRenamed("EURAmount", "eur_amount")
  .withColumnRenamed("AmountInEUR", "amount_in_eur")
  .withColumnRenamed("AmountInUSD", "amount_in_usd")
  .withColumnRenamed("DocumentFXProfitAmountInMerchantPreferredCurrency", "document_fx_profit_amount_in_merchant_preferred_currency")
  .withColumnRenamed("DocumentFXProfitAmountInEUR", "document_fx_profit_amount_in_eur")
  .withColumnRenamed("DocumentFXProfitAmountInUSD", "document_fx_profit_amount_in_usd")
  .withColumnRenamed("MerchantPreferredCurrency", "merchant_preferred_currency")
  .withColumnRenamed("AmountInMerchantPreferredCurrency", "amount_in_merchant_preferred_currency")
  .withColumnRenamed("AmountInPaymentRequestorPreferredCurrency", "amount_in_payment_requestor_preferred_currency")
  .withColumnRenamed("PaymentRequestorPreferredCurrency", "payment_requestor_preferred_currency")
  .withColumnRenamed("Recloc", "recloc")
  .withColumnRenamed("ClientReferenceId", "client_reference_id")
  .withColumnRenamed("PRI", "pri")
  .withColumnRenamed("OfficeID", "office_id")
  .withColumnRenamed("yyyymmdd", "yyyymmdd")
  .withColumnRenamed("year", "year")
  .withColumnRenamed("month", "month")
  .withColumnRenamed("day", "day")
  .withColumnRenamed("Timestamp", "timestamp")

// Write to the PostgreSQL table
fx_box_app_events_df.write.mode("append")
  .jdbc(jdbcUrl, "fxbox_aggregations_qcp.pbi_fx_box_master", connectionProperties)

// COMMAND ----------

val command = """
ANALYZE fxbox_aggregations_qcp.pbi_fx_box_master;
"""

executeCommand(jdbcUrl, connectionProperties, command)

// COMMAND ----------

val command = """
CREATE TABLE IF NOT EXISTS fxbox_aggregations_qcp.fx_box_agg_optin_counts (
  merchant_code VARCHAR, 
  office_id VARCHAR, 
  country_code VARCHAR, 
  date_yyyymmdd DATE,
  optin_count INT,
  total_count INT,
  UNIQUE (merchant_code, office_id, country_code, date_yyyymmdd)
);
"""

executeCommand(jdbcUrl, connectionProperties, command)

// COMMAND ----------

val command = """
with optin_calc as (
SELECT 
  merchant_code, 
  office_id, 
  country_code, 
  TO_DATE(yyyymmdd::text, 'YYYYMMDD') AS date_yyyymmdd,
  SUM(CASE WHEN optin = 'Y' THEN 1 ELSE 0 END) AS optin_count,
  SUM(CASE WHEN optin IS NOT NULL THEN 1 ELSE 0 END) AS total_count
FROM 
  fxbox_aggregations_qcp.pbi_fx_box_master 
WHERE 
  transaction_type = 'CurrencyConversion'
  AND trigger <> 'OnDemand'
  AND TO_DATE(yyyymmdd::text, 'YYYYMMDD') >= current_date - interval '2 days'
GROUP BY 
  merchant_code, office_id, country_code, TO_DATE(yyyymmdd::text, 'YYYYMMDD')
)

INSERT INTO fxbox_aggregations_qcp.fx_box_agg_optin_counts (
  merchant_code,
  office_id,
  country_code,
  optin_count,
  total_count,
  date_yyyymmdd
)
SELECT 
  merchant_code,
  office_id,
  country_code,
  optin_count,
  total_count,
  date_yyyymmdd
FROM optin_calc
ON CONFLICT (merchant_code, office_id, country_code, date_yyyymmdd) 
DO UPDATE SET 
  optin_count = EXCLUDED.optin_count,
  total_count = EXCLUDED.total_count;
"""

executeCommand(jdbcUrl, connectionProperties, command)

// COMMAND ----------

val command = """
ANALYZE fxbox_aggregations_qcp.fx_box_agg_optin_counts;
"""

executeCommand(jdbcUrl, connectionProperties, command)

// COMMAND ----------

val query = """
select date_yyyymmdd, count(*) from fxbox_aggregations_qcp.fx_box_agg_optin_counts group by date_yyyymmdd order by date_yyyymmdd desc;
"""

executeQuery(jdbcUrl, connectionProperties, query)

// COMMAND ----------

val query = """
select * from fxbox_aggregations_qcp.fx_box_agg_optin_counts order by date_yyyymmdd desc limit 100;
"""

executeQuery(jdbcUrl, connectionProperties, query)

// COMMAND ----------

val command = """
CREATE TABLE IF NOT EXISTS fxbox_aggregations_qcp.fx_box_agg_currency_pairs (
  merchant_code VARCHAR, 
  office_id VARCHAR, 
  country_code VARCHAR, 
  date_yyyymmdd DATE,
  original_currency VARCHAR,
  currency_pair VARCHAR,
  transactions BIGINT,
  volume DECIMAL(15,2),
  amount_in_eur DECIMAL(15,2),
  amount_in_usd DECIMAL(15,2),
  amount_in_merchant_preferred_currency DECIMAL(15,2),
  UNIQUE (merchant_code, office_id, country_code, original_currency, currency_pair, date_yyyymmdd)
);
"""

executeCommand(jdbcUrl, connectionProperties, command)

// COMMAND ----------

val command = """
WITH filter_base_cte AS (
  SELECT 
    *, 
    TO_DATE(yyyymmdd::text, 'YYYYMMDD') AS date_yyyymmdd
  FROM 
    fxbox_aggregations_qcp.pbi_fx_box_master
  WHERE 
    recloc IS NOT NULL AND 
    transaction_type = 'CurrencyConversion' AND 
    step = 'Confirmation' AND 
    action = 'Accept' AND 
    trigger = 'Authorization' AND 
    currency_conversion_offer_type = 'MCP' AND
    TO_DATE(yyyymmdd::text, 'YYYYMMDD') >= current_date - interval '2 days'
),
office_date_cte AS (
  SELECT 
    merchant_code, 
    office_id, 
    country_code, 
    date_yyyymmdd,
    COUNT(*) AS count_group
  FROM filter_base_cte 
  GROUP BY merchant_code, office_id, country_code, date_yyyymmdd
),
trans_currency_pair_cte AS (
  SELECT 
    merchant_code, 
    office_id, 
    country_code, 
    date_yyyymmdd,
    CONCAT(original_currency, '-', selected_currency) AS currency_pair, 
    COUNT(*) AS count_currency_pair,
    SUM(COALESCE(amount_in_eur::numeric, eur_amount::numeric)) AS amount_in_eur,
    SUM(COALESCE(amount_in_usd::numeric, usd_amount::numeric)) AS amount_in_usd,
    SUM(COALESCE(amount_in_merchant_preferred_currency::numeric, 0)) AS amount_in_merchant_preferred_currency
  FROM filter_base_cte 
  GROUP BY merchant_code, office_id, country_code, date_yyyymmdd, currency_pair
),
final_cte AS (
  SELECT
    c.merchant_code, 
    c.office_id, 
    c.country_code, 
    CAST(c.date_yyyymmdd AS DATE) AS date_yyyymmdd,
    SUBSTRING(t.currency_pair, 1, 3) AS original_currency,
    t.currency_pair,
    CAST(t.count_currency_pair AS BIGINT) AS transactions,
    CAST(COALESCE((t.count_currency_pair::float / c.count_group) * 100, 0) AS DECIMAL(15,2)) AS volume,
    CAST(t.amount_in_eur AS DECIMAL(15,2)) AS amount_in_eur,
    CAST(t.amount_in_usd AS DECIMAL(15,2)) AS amount_in_usd,
    CAST(t.amount_in_merchant_preferred_currency AS DECIMAL(15,2)) AS amount_in_merchant_preferred_currency
  FROM 
    trans_currency_pair_cte t 
  LEFT JOIN 
    office_date_cte c 
  ON
    COALESCE(t.merchant_code, 'UNKNOWN') = COALESCE(c.merchant_code, 'UNKNOWN') AND
    COALESCE(t.office_id, 'UNKNOWN') = COALESCE(c.office_id, 'UNKNOWN') AND
    COALESCE(t.country_code, 'UNKNOWN') = COALESCE(c.country_code, 'UNKNOWN') AND
    t.date_yyyymmdd = c.date_yyyymmdd
  ORDER BY merchant_code, office_id, country_code, date_yyyymmdd
)
INSERT INTO fxbox_aggregations_qcp.fx_box_agg_currency_pairs (
  merchant_code,
  office_id,
  country_code,
  original_currency,
  currency_pair,
  transactions,
  volume, 
  amount_in_eur,
  amount_in_usd,
  amount_in_merchant_preferred_currency,
  date_yyyymmdd
)
SELECT 
  merchant_code,
  office_id,
  country_code,
  original_currency,
  currency_pair,
  transactions,
  volume, 
  amount_in_eur,
  amount_in_usd,
  amount_in_merchant_preferred_currency,
  date_yyyymmdd
FROM final_cte
ON CONFLICT (merchant_code, office_id, country_code, original_currency, currency_pair, date_yyyymmdd) 
DO UPDATE SET 
  transactions = EXCLUDED.transactions,
  volume = EXCLUDED.volume,
  amount_in_eur = EXCLUDED.amount_in_eur,
  amount_in_usd = EXCLUDED.amount_in_usd,
  amount_in_merchant_preferred_currency = EXCLUDED.amount_in_merchant_preferred_currency;
"""

executeCommand(jdbcUrl, connectionProperties, command)

// COMMAND ----------

val command = """
ANALYZE fxbox_aggregations_qcp.fx_box_agg_currency_pairs;
"""

executeCommand(jdbcUrl, connectionProperties, command)

// COMMAND ----------

val query = """
select * from fxbox_aggregations_qcp.fx_box_agg_currency_pairs order by date_yyyymmdd desc limit 100;
"""

executeQuery(jdbcUrl, connectionProperties, query)

// COMMAND ----------

val query = """
select date_yyyymmdd, count(*) from fxbox_aggregations_qcp.fx_box_agg_currency_pairs group by date_yyyymmdd order by date_yyyymmdd desc;
"""

executeQuery(jdbcUrl, connectionProperties, query)

// COMMAND ----------

val command = """
CREATE TABLE IF NOT EXISTS fxbox_aggregations_qcp.fx_box_agg_amounts (
  merchant_code VARCHAR, 
  office_id VARCHAR, 
  country_code VARCHAR, 
  date_yyyymmdd DATE,
  selected_currency VARCHAR,
  amount_in_eur DECIMAL(15,2),
  amount_in_usd DECIMAL(15,2),
  amount_in_merchant_preferred_currency DECIMAL(15,2),
  merchant_preferred_currency VARCHAR,
  document_fx_profit_amount_in_eur DECIMAL(15,2),
  document_fx_profit_amount_in_usd DECIMAL(15,2),
  document_fx_profit_amount_in_merchant_preferred_currency DECIMAL(15,2),
  UNIQUE (merchant_code, office_id, country_code, selected_currency, merchant_preferred_currency, date_yyyymmdd)
);
"""

executeCommand(jdbcUrl, connectionProperties, command)

// COMMAND ----------

val command = """
WITH filter_base_cte AS (
  SELECT 
    *,
    TO_DATE(yyyymmdd::text, 'YYYYMMDD') AS date_yyyymmdd
  FROM fxbox_aggregations_qcp.pbi_fx_box_master 
  WHERE 
    recloc IS NOT NULL AND 
    transaction_type = 'CurrencyConversion' AND 
    step = 'Confirmation' AND 
    action = 'Accept' AND 
    trigger = 'Authorization' AND 
    currency_conversion_offer_type = 'MCP' AND
    TO_DATE(yyyymmdd::text, 'YYYYMMDD') >= current_date - interval '2 days'
),
final_cte AS (
  SELECT 
    merchant_code,
    office_id,
    country_code,
    date_yyyymmdd,
    selected_currency,
    SUM(COALESCE(amount_in_eur::numeric, eur_amount::numeric)) AS amount_in_eur,
    SUM(COALESCE(amount_in_usd::numeric, usd_amount::numeric)) AS amount_in_usd,
    SUM(COALESCE(amount_in_merchant_preferred_currency::numeric, 0)) AS amount_in_merchant_preferred_currency,
    FIRST_VALUE(COALESCE(merchant_preferred_currency, 'UNKNOWN')) OVER (PARTITION BY merchant_code, office_id, country_code, date_yyyymmdd, selected_currency) AS merchant_preferred_currency,
    SUM(COALESCE(document_fx_profit_amount_in_eur::numeric, 0)) AS document_fx_profit_amount_in_eur,
    SUM(COALESCE(document_fx_profit_amount_in_usd::numeric, 0)) AS document_fx_profit_amount_in_usd,
    SUM(COALESCE(document_fx_profit_amount_in_merchant_preferred_currency::numeric, 0)) AS document_fx_profit_amount_in_merchant_preferred_currency
  FROM 
    filter_base_cte 
  GROUP BY 
    merchant_code,
    office_id,
    country_code,
    date_yyyymmdd,
    selected_currency,
    merchant_preferred_currency
  ORDER BY 
    date_yyyymmdd DESC
)
INSERT INTO fxbox_aggregations_qcp.fx_box_agg_amounts (
  merchant_code, 
  office_id, 
  country_code, 
  selected_currency, 
  amount_in_eur, 
  amount_in_usd, 
  amount_in_merchant_preferred_currency, 
  merchant_preferred_currency, 
  document_fx_profit_amount_in_eur, 
  document_fx_profit_amount_in_usd, 
  document_fx_profit_amount_in_merchant_preferred_currency, 
  date_yyyymmdd
)
SELECT DISTINCT ON (merchant_code, office_id, country_code, selected_currency, merchant_preferred_currency, date_yyyymmdd)
  CAST(merchant_code AS VARCHAR) AS merchant_code, 
  CAST(office_id AS VARCHAR) AS office_id, 
  CAST(country_code AS VARCHAR) AS country_code, 
  CAST(selected_currency AS VARCHAR) AS selected_currency,
  CAST(amount_in_eur AS NUMERIC(15,2)) AS amount_in_eur,
  CAST(amount_in_usd AS NUMERIC(15,2)) AS amount_in_usd,
  CAST(amount_in_merchant_preferred_currency AS NUMERIC(15,2)) AS amount_in_merchant_preferred_currency,
  CAST(merchant_preferred_currency AS VARCHAR) AS merchant_preferred_currency,
  CAST(document_fx_profit_amount_in_eur AS NUMERIC(15,2)) AS document_fx_profit_amount_in_eur,
  CAST(document_fx_profit_amount_in_usd AS NUMERIC(15,2)) AS document_fx_profit_amount_in_usd,
  CAST(document_fx_profit_amount_in_merchant_preferred_currency AS NUMERIC(15,2)) AS document_fx_profit_amount_in_merchant_preferred_currency,
  CAST(date_yyyymmdd AS DATE) AS date_yyyymmdd
FROM final_cte
ON CONFLICT (merchant_code, office_id, country_code, selected_currency, merchant_preferred_currency, date_yyyymmdd) 
DO UPDATE SET 
  amount_in_eur = EXCLUDED.amount_in_eur,
  amount_in_usd = EXCLUDED.amount_in_usd,
  amount_in_merchant_preferred_currency = EXCLUDED.amount_in_merchant_preferred_currency,
  document_fx_profit_amount_in_eur = EXCLUDED.document_fx_profit_amount_in_eur,
  document_fx_profit_amount_in_usd = EXCLUDED.document_fx_profit_amount_in_usd,
  document_fx_profit_amount_in_merchant_preferred_currency = EXCLUDED.document_fx_profit_amount_in_merchant_preferred_currency;
"""

executeCommand(jdbcUrl, connectionProperties, command)

// COMMAND ----------

val command = """
ANALYZE fxbox_aggregations_qcp.fx_box_agg_amounts;
"""

executeCommand(jdbcUrl, connectionProperties, command)

// COMMAND ----------

val query = """
select * from fxbox_aggregations_qcp.fx_box_agg_amounts order by date_yyyymmdd desc limit 100;
"""

executeQuery(jdbcUrl, connectionProperties, query)

// COMMAND ----------

val query = """
select date_yyyymmdd, count(*) from fxbox_aggregations_qcp.fx_box_agg_amounts group by date_yyyymmdd order by date_yyyymmdd desc;
"""

executeQuery(jdbcUrl, connectionProperties, query)

// COMMAND ----------

val command = """
CREATE TABLE IF NOT EXISTS fxbox_aggregations_qcp.fx_box_agg_country_vendor_counts (
  merchant_code VARCHAR, 
  office_id VARCHAR, 
  country_code VARCHAR, 
  date_yyyymmdd DATE,
  vendor_code VARCHAR,
  records_count BIGINT,
  UNIQUE (merchant_code, office_id, country_code, vendor_code, date_yyyymmdd)
);
"""

executeCommand(jdbcUrl, connectionProperties, command)

// COMMAND ----------

val command = """
WITH filter_base_cte AS (
  SELECT 
    *,
    TO_DATE(yyyymmdd::text, 'YYYYMMDD') AS date_yyyymmdd
  FROM fxbox_aggregations_qcp.pbi_fx_box_master 
  WHERE 
    recloc IS NOT NULL AND 
    transaction_type = 'CurrencyConversion' AND 
    step = 'Confirmation' AND 
    action = 'Accept' AND 
    trigger = 'Authorization' AND 
    currency_conversion_offer_type = 'MCP' AND
    TO_DATE(yyyymmdd::text, 'YYYYMMDD') >= current_date - interval '2 days'
),
final_cte AS (
  SELECT 
    merchant_code,
    office_id,
    country_code,
    date_yyyymmdd,
    vendor_code,
    COUNT(*) AS records_count
  FROM 
    filter_base_cte 
  GROUP BY 
    merchant_code,
    office_id,
    country_code,
    date_yyyymmdd,
    vendor_code
  ORDER BY 
    date_yyyymmdd DESC
)
INSERT INTO fxbox_aggregations_qcp.fx_box_agg_country_vendor_counts (
  merchant_code, 
  office_id, 
  country_code, 
  vendor_code, 
  records_count, 
  date_yyyymmdd
)
SELECT 
  CAST(merchant_code AS VARCHAR) AS merchant_code, 
  CAST(office_id AS VARCHAR) AS office_id, 
  CAST(country_code AS VARCHAR) AS country_code, 
  CAST(vendor_code AS VARCHAR) AS vendor_code,
  CAST(records_count AS BIGINT) AS records_count,
  CAST(date_yyyymmdd AS DATE) AS date_yyyymmdd
FROM 
  final_cte
ON CONFLICT (merchant_code, office_id, country_code, vendor_code, date_yyyymmdd) 
DO UPDATE SET 
  records_count = EXCLUDED.records_count;
"""

executeCommand(jdbcUrl, connectionProperties, command)

// COMMAND ----------

val command = """
ANALYZE fxbox_aggregations_qcp.fx_box_agg_country_vendor_counts;
"""

executeCommand(jdbcUrl, connectionProperties, command)

// COMMAND ----------

val query = """
select * from fxbox_aggregations_qcp.fx_box_agg_country_vendor_counts order by date_yyyymmdd desc limit 100;
"""

executeQuery(jdbcUrl, connectionProperties, query)

// COMMAND ----------

val query = """
select date_yyyymmdd, count(*) from fxbox_aggregations_qcp.fx_box_agg_country_vendor_counts group by date_yyyymmdd order by date_yyyymmdd desc;
"""

executeQuery(jdbcUrl, connectionProperties, query)

// COMMAND ----------

val command = """
CREATE TABLE IF NOT EXISTS fxbox_aggregations_qcp.fx_box_agg_recloc_doc_number_counts (
  merchant_code VARCHAR, 
  office_id VARCHAR, 
  country_code VARCHAR, 
  recloc_count BIGINT,
  document_number_count BIGINT,
  date_yyyymmdd DATE,
  UNIQUE (merchant_code, office_id, country_code, date_yyyymmdd)
);
"""

executeCommand(jdbcUrl, connectionProperties, command)

// COMMAND ----------

val command = """
WITH filter_base_cte AS (
  SELECT DISTINCT
    *,
    TO_DATE(yyyymmdd::text, 'YYYYMMDD') AS date_yyyymmdd
  FROM fxbox_aggregations_qcp.pbi_fx_box_master 
  WHERE 
    recloc IS NOT NULL AND 
    transaction_type = 'Capture' AND
    step = 'Trigger' AND
    status = 'OK' AND
    currency_conversion_offer_type = 'MCP' AND
    TO_DATE(yyyymmdd::text, 'YYYYMMDD') >= current_date - interval '2 days'
),
final_cte AS (
  SELECT
    merchant_code,
    office_id,
    country_code,
    date_yyyymmdd,
    COUNT(DISTINCT recloc) AS recloc_count,
    COUNT(DISTINCT document_number) AS document_number_count
  FROM filter_base_cte
  GROUP BY
    merchant_code,
    office_id,
    country_code,
    date_yyyymmdd
  ORDER BY date_yyyymmdd DESC
)
INSERT INTO fxbox_aggregations_qcp.fx_box_agg_recloc_doc_number_counts (
  merchant_code, 
  office_id, 
  country_code, 
  recloc_count, 
  document_number_count, 
  date_yyyymmdd
)
SELECT 
  CAST(merchant_code AS VARCHAR) AS merchant_code, 
  CAST(office_id AS VARCHAR) AS office_id, 
  CAST(country_code AS VARCHAR) AS country_code, 
  CAST(recloc_count AS BIGINT) AS recloc_count,
  CAST(document_number_count AS BIGINT) AS document_number_count,
  CAST(date_yyyymmdd AS DATE) AS date_yyyymmdd
FROM final_cte
ON CONFLICT (merchant_code, office_id, country_code, date_yyyymmdd) 
DO UPDATE SET 
  recloc_count = EXCLUDED.recloc_count,
  document_number_count = EXCLUDED.document_number_count;
"""

executeCommand(jdbcUrl, connectionProperties, command)

// COMMAND ----------

val command = """
ANALYZE fxbox_aggregations_qcp.fx_box_agg_recloc_doc_number_counts;
"""

executeCommand(jdbcUrl, connectionProperties, command)

// COMMAND ----------

val query = """
select * from fxbox_aggregations_qcp.fx_box_agg_recloc_doc_number_counts order by date_yyyymmdd desc limit 100;
"""

executeQuery(jdbcUrl, connectionProperties, query)

// COMMAND ----------

val query = """
select date_yyyymmdd, count(*) as count from fxbox_aggregations_qcp.fx_box_agg_recloc_doc_number_counts group by date_yyyymmdd order by date_yyyymmdd desc;
"""

executeQuery(jdbcUrl, connectionProperties, query)

// COMMAND ----------

val command = """
CREATE TABLE IF NOT EXISTS fxbox_aggregations_qcp.fx_box_mcp_profit_amounts (
  merchant_code VARCHAR, 
  country_code VARCHAR, 
  date_yyyymmdd DATE,
  merchant_preferred_currency VARCHAR,
  document_fx_profit_amount_in_merchant_preferred_currency DECIMAL(15,2),
  document_fx_profit_amount_in_eur DECIMAL(15,2),
  document_fx_profit_amount_in_usd DECIMAL(15,2),
  UNIQUE (merchant_code, country_code, merchant_preferred_currency, date_yyyymmdd)
);
"""
executeCommand(jdbcUrl, connectionProperties, command)

// COMMAND ----------

val command = """
WITH mcp_profit_amt_cte AS (
  SELECT
    TO_DATE(yyyymmdd::text, 'YYYYMMDD') AS date_yyyymmdd,
    merchant_code, 
    SPLIT_PART(client_reference_id, '_', 3) AS pri,
    merchant_preferred_currency,
    CAST(COALESCE(document_fx_profit_amount_in_merchant_preferred_currency::numeric, 0) AS DECIMAL(15,2)) AS document_fx_profit_amount_in_merchant_preferred_currency,
    CAST(COALESCE(document_fx_profit_amount_in_eur::numeric, 0) AS DECIMAL(15,2)) AS document_fx_profit_amount_in_eur,
    CAST(COALESCE(document_fx_profit_amount_in_usd::numeric, 0) AS DECIMAL(15,2)) AS document_fx_profit_amount_in_usd
  FROM 
    fxbox_aggregations_qcp.pbi_fx_box_master
  WHERE
    transaction_type = 'FXBox'
    AND step = 'Trigger'
    AND (document_fx_profit_amount_in_eur IS NOT NULL OR document_fx_profit_amount_in_usd IS NOT NULL)
    AND TO_DATE(yyyymmdd::text, 'YYYYMMDD') >= current_date - interval '2 days'
),
pri_country_code_cte AS (
  SELECT pri, country_code 
  FROM (
    SELECT pri, country_code, RANK() OVER (PARTITION BY pri ORDER BY step, country_code) AS rnk 
    FROM (
      SELECT DISTINCT 
        pri, 
        country_code,
        step
      FROM 
        fxbox_aggregations_qcp.pbi_fx_box_master 
      WHERE 
        recloc IS NOT NULL 
        AND (
          (transaction_type = 'CurrencyConversion' AND step = 'Confirmation' AND trigger = 'Authorization') OR
          (transaction_type = 'Capture' AND step = 'Trigger' AND status = 'OK')
        )
        AND TO_DATE(yyyymmdd::text, 'YYYYMMDD') >= current_date - interval '180 days'
        AND pri IN (
          SELECT DISTINCT pri 
          FROM mcp_profit_amt_cte
        )
    ) subquery
  ) ranked 
  WHERE rnk = 1
),
final_cte AS (
  SELECT 
    CAST(a.merchant_code AS VARCHAR) AS merchant_code,
    CAST(b.country_code AS VARCHAR) AS country_code, 
    CAST(COALESCE(a.merchant_preferred_currency::varchar, 'UNKNOWN') AS VARCHAR) AS merchant_preferred_currency,
    CAST(SUM(a.document_fx_profit_amount_in_merchant_preferred_currency) AS DECIMAL(15,2)) AS document_fx_profit_amount_in_merchant_preferred_currency,
    CAST(SUM(a.document_fx_profit_amount_in_eur) AS DECIMAL(15,2)) AS document_fx_profit_amount_in_eur,
    CAST(SUM(a.document_fx_profit_amount_in_usd) AS DECIMAL(15,2)) AS document_fx_profit_amount_in_usd,
    CAST(a.date_yyyymmdd AS DATE) AS date_yyyymmdd
  FROM mcp_profit_amt_cte a 
  LEFT JOIN pri_country_code_cte b ON a.pri = b.pri
  GROUP BY a.date_yyyymmdd, a.merchant_code, b.country_code, a.merchant_preferred_currency
)
INSERT INTO fxbox_aggregations_qcp.fx_box_mcp_profit_amounts (
  merchant_code, 
  country_code, 
  merchant_preferred_currency, 
  document_fx_profit_amount_in_merchant_preferred_currency, 
  document_fx_profit_amount_in_eur, 
  document_fx_profit_amount_in_usd, 
  date_yyyymmdd
)
SELECT DISTINCT ON (merchant_code, country_code, merchant_preferred_currency, date_yyyymmdd)
  CAST(merchant_code AS VARCHAR) AS merchant_code, 
  CAST(country_code AS VARCHAR) AS country_code, 
  CAST(merchant_preferred_currency AS VARCHAR) AS merchant_preferred_currency,
  CAST(document_fx_profit_amount_in_merchant_preferred_currency AS NUMERIC(15,2)) AS document_fx_profit_amount_in_merchant_preferred_currency,
  CAST(document_fx_profit_amount_in_eur AS NUMERIC(15,2)) AS document_fx_profit_amount_in_eur,
  CAST(document_fx_profit_amount_in_usd AS NUMERIC(15,2)) AS document_fx_profit_amount_in_usd,
  CAST(date_yyyymmdd AS DATE) AS date_yyyymmdd
FROM final_cte
ON CONFLICT (merchant_code, country_code, merchant_preferred_currency, date_yyyymmdd) 
DO UPDATE SET 
  document_fx_profit_amount_in_merchant_preferred_currency = EXCLUDED.document_fx_profit_amount_in_merchant_preferred_currency,
  document_fx_profit_amount_in_eur = EXCLUDED.document_fx_profit_amount_in_eur,
  document_fx_profit_amount_in_usd = EXCLUDED.document_fx_profit_amount_in_usd;
  """

executeCommand(jdbcUrl, connectionProperties, command)


// COMMAND ----------

val command = """
ANALYZE fxbox_aggregations_qcp.fx_box_mcp_profit_amounts;
"""

executeCommand(jdbcUrl, connectionProperties, command)

// COMMAND ----------

val query = """
select * from fxbox_aggregations_qcp.fx_box_mcp_profit_amounts order by date_yyyymmdd desc limit 100;
"""

executeQuery(jdbcUrl, connectionProperties, query)

// COMMAND ----------

val query = """
select date_yyyymmdd, count(*) as count from fxbox_aggregations_qcp.fx_box_mcp_profit_amounts group by date_yyyymmdd order by date_yyyymmdd desc;
"""

executeQuery(jdbcUrl, connectionProperties, query)

// COMMAND ----------

val command = """
ANALYZE fxbox_aggregations_qcp.fx_box_agg_optin_ratio;
ANALYZE fxbox_aggregations_qcp.fx_box_agg_currency_pairs;
ANALYZE fxbox_aggregations_qcp.fx_box_agg_amounts;
ANALYZE fxbox_aggregations_qcp.fx_box_agg_country_vendor_counts;
ANALYZE fxbox_aggregations_qcp.fx_box_agg_recloc_doc_number_counts;
ANALYZE fxbox_aggregations_qcp.fx_box_mcp_profit_amounts;
"""

executeCommand(jdbcUrl, connectionProperties, command)

// COMMAND ----------

// Define the optimized CREATE INDEX commands
val createIndexCommands = Seq(
  """CREATE INDEX IF NOT EXISTS idx_pbi_fx_box_master_recloc_transaction_type ON fxbox_aggregations_qcp.pbi_fx_box_master (recloc, transaction_type);""",
  """CREATE INDEX IF NOT EXISTS idx_pbi_fx_box_master_step_trigger ON fxbox_aggregations_qcp.pbi_fx_box_master (step, trigger);""",
  """CREATE INDEX IF NOT EXISTS idx_pbi_fx_box_master_yyyymmdd ON fxbox_aggregations_qcp.pbi_fx_box_master (yyyymmdd);""",
  """CREATE INDEX IF NOT EXISTS idx_fx_box_agg_currency_pairs_date ON fxbox_aggregations_qcp.fx_box_agg_currency_pairs (date_yyyymmdd);""",
  """CREATE INDEX IF NOT EXISTS idx_fx_box_agg_currency_pairs_merchant_office_country ON fxbox_aggregations_qcp.fx_box_agg_currency_pairs (merchant_code, office_id, country_code);""",
  """CREATE INDEX IF NOT EXISTS idx_fx_box_agg_currency_pairs_currency_pair ON fxbox_aggregations_qcp.fx_box_agg_currency_pairs (currency_pair);""",
  """CREATE INDEX IF NOT EXISTS idx_fx_box_agg_amounts_date ON fxbox_aggregations_qcp.fx_box_agg_amounts (date_yyyymmdd);""",
  """CREATE INDEX IF NOT EXISTS idx_fx_box_agg_amounts_merchant_office_country ON fxbox_aggregations_qcp.fx_box_agg_amounts (merchant_code, office_id, country_code);""",
  """CREATE INDEX IF NOT EXISTS idx_fx_box_agg_amounts_selected_currency ON fxbox_aggregations_qcp.fx_box_agg_amounts (selected_currency);""",
  """CREATE INDEX IF NOT EXISTS idx_fx_box_agg_country_vendor_counts_date ON fxbox_aggregations_qcp.fx_box_agg_country_vendor_counts (date_yyyymmdd);""",
  """CREATE INDEX IF NOT EXISTS idx_fx_box_agg_country_vendor_counts_merchant_office_country_vendor ON fxbox_aggregations_qcp.fx_box_agg_country_vendor_counts (merchant_code, office_id, country_code, vendor_code);""",
  """CREATE INDEX IF NOT EXISTS idx_fx_box_agg_recloc_doc_number_counts_date ON fxbox_aggregations_qcp.fx_box_agg_recloc_doc_number_counts (date_yyyymmdd);""",
  """CREATE INDEX IF NOT EXISTS idx_fx_box_agg_recloc_doc_number_counts_merchant_office_country ON fxbox_aggregations_qcp.fx_box_agg_recloc_doc_number_counts (merchant_code, office_id, country_code);""",
  """CREATE INDEX IF NOT EXISTS idx_fx_box_mcp_profit_amounts_date ON fxbox_aggregations_qcp.fx_box_mcp_profit_amounts (date_yyyymmdd);""",
  """CREATE INDEX IF NOT EXISTS idx_fx_box_mcp_profit_amounts_merchant_country ON fxbox_aggregations_qcp.fx_box_mcp_profit_amounts (merchant_code, country_code);""",
  """CREATE INDEX IF NOT EXISTS idx_fx_box_agg_optin_counts_date ON fxbox_aggregations_qcp.fx_box_agg_optin_counts (date_yyyymmdd);""",
  """CREATE INDEX IF NOT EXISTS idx_fx_box_agg_optin_counts_merchant_office_country ON fxbox_aggregations_qcp.fx_box_agg_optin_counts (merchant_code, office_id, country_code);""",
  """CREATE UNIQUE INDEX IF NOT EXISTS idx_unique_optin_conflict ON fxbox_aggregations_qcp.fx_box_agg_optin_counts (merchant_code, office_id, country_code, date_yyyymmdd);"""
)

// Execute each CREATE INDEX command
createIndexCommands.foreach { command =>
  executeCommand(jdbcUrl, connectionProperties, command)
}

// COMMAND ----------


```


#### Short summary: 

empty definition using pc, found symbol in pc: `<none>`.