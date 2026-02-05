$(document).ready(function() {
	$('#dataTables-example').DataTable({
		"bPaginate": false,
		responsive : true,
		"order": [[ 2, "desc" ]]
	});
	
	$('#dataTables-example2').DataTable({
		"bPaginate": false,
		responsive : true,
		"order": [[ 2, "desc" ]]
	});
});