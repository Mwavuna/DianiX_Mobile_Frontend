package com.networkX.dianix

import androidx.compose.foundation.background
import androidx.compose.foundation.layout.Arrangement
import androidx.compose.foundation.layout.Column
import androidx.compose.foundation.layout.Row
import androidx.compose.foundation.layout.Spacer
import androidx.compose.foundation.layout.fillMaxSize
import androidx.compose.foundation.layout.fillMaxWidth
import androidx.compose.foundation.layout.height
import androidx.compose.foundation.layout.padding
import androidx.compose.foundation.layout.width
import androidx.compose.foundation.lazy.LazyColumn
import androidx.compose.material3.Card
import androidx.compose.material3.CardDefaults
import androidx.compose.material3.Divider
import androidx.compose.material3.ExperimentalMaterial3Api
import androidx.compose.material3.ExposedDropdownMenuBox
import androidx.compose.material3.MaterialTheme
import androidx.compose.material3.Scaffold
import androidx.compose.material3.Text
import androidx.compose.material3.TopAppBar
import androidx.compose.runtime.Composable
import androidx.compose.runtime.getValue
import androidx.compose.runtime.mutableStateOf
import androidx.compose.runtime.remember
import androidx.compose.runtime.saveable.rememberSaveable
import androidx.compose.runtime.setValue
import androidx.compose.ui.Modifier
import androidx.compose.ui.graphics.Color
import androidx.compose.ui.tooling.preview.Preview
import androidx.compose.ui.unit.dp

@OptIn(ExperimentalMaterial3Api::class)
@Composable
fun Home(
    modifier: Modifier
) {
    Scaffold(
topBar = {
    TopAppBar(
        title = {
            Column {
                Text(
                    "NETWORK OPERATIONS CENTER",
                    color = MaterialTheme.colorScheme.primary
                )

                Text(
                    "Monitoring active infrastructure",
                    style = MaterialTheme.typography.labelSmall
                )
            }
        }
    )
}
    ) { paddingValues ->
        Column(
            Modifier
                .fillMaxSize()
                .padding(paddingValues)
                .padding(16.dp)
        ) {
            val ranges = remember {
                mutableListOf(
                    "192.168.1.20",
                    "172.16.3.20",
                    "10.1.5.7",
                    "192.168.1.20",
                    "172.16.3.20",
                    "10.1.5.7",
                    "192.168.1.20",
                    "172.16.3.20",
                    "10.1.5.7",
                )
            }

            var rangeExpanded by rememberSaveable {
                mutableStateOf(false)
            }

            var range by rememberSaveable {
                mutableStateOf(ranges.first())
            }


            Card(
                colors = CardDefaults.cardColors(
                    containerColor =
                        MaterialTheme.colorScheme.surface.copy(alpha = 0.7f)
                ),
                elevation = CardDefaults.cardElevation(10.dp)
            ) {

            Column(
                Modifier
                    .fillMaxWidth()
                    .padding(16.dp)

            ) {
                Row(Modifier.fillMaxWidth()) {
                    Text(
                        text = "IP Range : "
                    )

                    Spacer(Modifier.width(8.dp))

                    Text(
                        text = "192.168.1.20"
                    )
                    ExposedDropdownMenuBox(
                        expanded = rangeExpanded,
                        onExpandedChange = { rangeExpanded = it }
                    ) {


                    }

                }

                Spacer(Modifier.height(16.dp))
                Row(Modifier.fillMaxWidth()) {
                    Text(
                        text = "MODE : "
                    )

                    Spacer(Modifier.width(8.dp))

                    Text(
                        text = "PTP"
                    )

                }
                Spacer(Modifier.height(16.dp))
                Row(Modifier.fillMaxWidth()) {
                    Text(
                        text = "STATE : "
                    )

                    Spacer(Modifier.width(8.dp))

                    Text(
                        text = "BOTH"
                    )

                }
            }
            }


Spacer(Modifier.height(16.dp))
            Row(Modifier
                .fillMaxWidth(),
                horizontalArrangement = Arrangement.SpaceBetween

            ){
                Text(
                    text = "IP_ADDRRESS"
                )


                Text(
                    text = "STATE"
                )


                Text(
                    text = "OWNER"
                )
            }
            Divider()
            Spacer(Modifier.height(8.dp))
            LazyColumn(

            ) {
                items(1128) { item ->
                    Row(Modifier
                        .fillMaxWidth(),
                        horizontalArrangement = Arrangement.SpaceBetween

                    ) {
                        Text(
                            text = "192.168.1.20"
                        )


                        Text(
                            text = "ASSIGNED"
                        )


                        Text(
                            text = "DIANI_DNL"
                        )

                    }
                    Spacer(Modifier
                        .height(8.dp)
                        .background(Color.Cyan)

                    )
                }
            }
        }
    }
}

@Preview(showSystemUi = true, showBackground = true)
@Composable
fun Test(
){
    Home(modifier= Modifier)
}