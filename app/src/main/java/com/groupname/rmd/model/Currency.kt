package com.groupname.rmd.model

import com.google.gson.annotations.SerializedName

data class Currency(
  @SerializedName("ccy")
  val fromCurrency: String,
  @SerializedName("base_ccy")
  val toCurrency: String,
  @SerializedName("buy")
  val buy: String,
  @SerializedName("sale")
  val sale: String
)
