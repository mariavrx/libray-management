$(function() {
	var sum = $.pivotUtilities.aggregatorTemplates.sum;
	var numberFormat = $.pivotUtilities.numberFormat;
	var intFormat = numberFormat({
		digitsAfterDecimal : 0
	});

	// var input = jQuery.parseJSON($("#json-data").html());
	// var dateFormat = $.pivotUtilities.derivers.dateFormat;
	// var sortAs = $.pivotUtilities.sortAs;
	// $("#output").pivot(input, {
	//
	// rows : [ "createDate" ],
	// cols : [ "flowName", "billMethod" ],
	// aggregator : sum(intFormat)([ "sumAmount" ]),
	// sorters : function(attr) {
	//
	// if (attr == "createDate") {
	// return function(a, b) {
	// return new Date(b) - new Date(a);
	// };
	// }
	// },
	//
	// });

	var input = $("#dataTables-example");

	// var dateFormat = $.pivotUtilities.derivers.dateFormat;
	// var sortAs = $.pivotUtilities.sortAs;
	var userName = $("#userName").text();

	if (userName != "gboard2") {

		$("#output").pivot(input, {
			rows : [ "Insert Date" ],

			cols : [ "Reason" ],
			aggregator : sum(intFormat)([ "Total Amount" ]),
			sorters : function(attr) {

				if (attr == "Insert Date") {
					return function(a, b) {
						if (b < a)
							return -1;
						else if (b > a)
							return 1;
						else
							return 0;
					};
				}
			},

		});
	}else {
		$("#amountHeader").hide();
	}
});
$(function() {
	var sum = $.pivotUtilities.aggregatorTemplates.sum;
	var numberFormat = $.pivotUtilities.numberFormat;
	var intFormat = numberFormat({
		digitsAfterDecimal : 0
	});

	var input = $("#dataTables-example2");
	$("#output2").pivot(input, {
		rows : [ "Insert Date" ],
		cols : [ "Reason" ],
		aggregator : sum(intFormat)([ "Number of Charges" ]),
		sorters : function(attr) {

			if (attr == "Insert Date") {
				return function(a, b) {

					if (b < a)
						return -1;
					else if (b > a)
						return 1;
					else
						return 0;

				};
			}
		},
	});
});