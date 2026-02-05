$(function() {
	var sum = $.pivotUtilities.aggregatorTemplates.sum;
	var numberFormat = $.pivotUtilities.numberFormat;
	var intFormat = numberFormat({
		digitsAfterDecimal : 0
	});

	var input = $("#dataTables-example");

	$("#output").pivot(input, {
		rows : [ "Insert Date" ],

		cols : [ "Registration Channel" ],
		aggregator : sum(intFormat)([ "New Subscribers" ]),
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
