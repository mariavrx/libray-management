$(function() {
    var sum = $.pivotUtilities.aggregatorTemplates.sum;
    var numberFormat = $.pivotUtilities.numberFormat;
    var intFormat = numberFormat({
        digitsAfterDecimal: 0
    });

    var input = $("#dataTables-example");

    var userName = $("#userName").text();

    if (userName != "gboard2") {
        $("#output").pivot(input, {
            rows: ["Insert Date"],
            cols: ["Reason"],
            aggregator: sum(intFormat)(["Total Amount"]),
            sorters: function(attr) {
                if (attr == "Insert Date") {
                    return function(a, b) {
                        if (b < a) return -1;
                        else if (b > a) return 1;
                        else return 0;
                    };
                }
            },
        });
    } else {
        $("#amountHeader").hide();
    }

    function exportPivotToCSV(pivotSelector, fileName) {
        var pivotTable = $(pivotSelector).find("table.pvtTable");
        if (pivotTable.length) {
            var csvData = tableToCSV(pivotTable);
            var blob = new Blob([csvData], { type: "text/csv;charset=utf-8;" });
            var link = document.createElement("a");
            link.href = URL.createObjectURL(blob);
            var currentDate = new Date();
            var formattedDate = currentDate.toISOString().split('T')[0].replace(/-/g, '_'); 
            var formattedTime = currentDate.toTimeString().split(' ')[0].replace(/:/g, '_'); 
            var formattedDateTime = formattedDate + "_" + formattedTime;
            link.download = fileName + formattedDateTime + ".csv";
            document.body.appendChild(link);
            link.click();
            document.body.removeChild(link);
        } else {
            console.error("Pivot table not found.");
        }
    }

    function tableToCSV(table) {
        var csv = [];
        table.find("tr").each(function(index) {
            var row = [];
            $(this).find("th, td").each(function() {
                var text = $(this).text().replace(/"/g, '""'); 
                row.push('"' + text + '"');
            });
            if (index === 0) {
                row.shift(); 
            }
            csv.push(row.join(","));
        });
        return csv.join("\n");
    }

    $("#exportCSV").on("click", function() {
        exportPivotToCSV("#output", "Sum_over_Total_Amount_");
    });

    var input2 = $("#dataTables-example2");
    $("#output2").pivot(input2, {
        rows: ["Insert Date"],
        cols: ["Reason"],
        aggregator: sum(intFormat)(["Number of Charges"]),
        sorters: function(attr) {
            if (attr == "Insert Date") {
                return function(a, b) {
                    if (b < a) return -1;
                    else if (b > a) return 1;
                    else return 0;
                };
            }
        },
    });

    $("#exportCSV2").on("click", function() {
        exportPivotToCSV("#output2", "Count_of_Charges_");
    });
});
