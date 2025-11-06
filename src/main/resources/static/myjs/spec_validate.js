$(document)
	.ready(
		function() {

			$("#specCodeError").hide();

			var specCodeError = false;

			$("#specNameError").hide();

			var specNameError = false;

			$("#specNoteError").hide();

			var specNoteError = false;

			function validate_specCode() {

				var val = $("#specCode").val();
				var exp = /^[A-Z]{4,12}$/;

				if (val == '') {
					$("#specCodeError").show();

					$("#specCodeError").html(
						"<b>code can not empty</b>");
					$("#specCodeError").css("color", "red");
					specCodeError = false;
				}

				else if (!exp.test(val)) {
					$("#specCodeError").show();

					$("#specCodeError").html(
						"<b>code can can be 4to 12</b>");
					$("#specCodeError").css("color", "red");
					specCodeError = false;
				}

				else {
					  var id=0;
					  if($("#id").val()!=undefined){
						  specCodeError=true;
						  id=$("#id").val();
					  }
					
					
					$.ajax({                 
						url: 'checkCode',
					    data: { "code": val,"id":id },
						  success: function(rexpTxt) {
							if (rexpTxt!= '') {
								$("#specCodeError").show();
                              $("#specCodeError").html(rexpTxt);
								$("#specCodeError").css("color", "red");
								specCodeError = false;
 							}
							else {

								$("#specCodeError").hide();
								specCodeError = true;
							}


						}
					});
					
				}

				return specCodeError;
			}
			function validate_specName() {

				var val = $("#specName").val();
				var exp = /^[A-Za-z0-9\s\.]{4,25}$/;

				if (val == '') {
					$("#specNameError").show();

					$("#specNameError").html(
						"<b>Name can not empty</b>");
					$("#specNameError").css("color", "red");
					specNameError = false;
				}

				else if (!exp.test(val)) {
					$("#specNameError").show();

					$("#specNameError").html(
						"<b>Nmae can can be 4to 12</b>");
					$("#specNameError").css("color", "red");
					specNameError = false;
				}

				else {

					$("#specNameError").hide();
					specNameError = true;

				}

				return specNameError;
			}

			function validate_specNote() {

				var val = $("#specNote").val();
				var exp = /^[A-Za-z0-9\s\-\.\,]{10,250}$/;

				if (val == '') {
					$("#specNoteError").show();

					$("#specNoteError").html(
						"<b>Name can not empty</b>");
					$("#specNoteError").css("color", "red");
					specNoteError = false;
				}

				else if (!exp.test(val)) {
					$("#specNoteError").show();

					$("#specNoteError")
						.html(
							"<b>Nmae can can be 10 to 150 and also space , and .</b>");
					$("#specNoteError").css("color", "red");
					specNoteError = false;
				}

				else {

					$("#specNoteError").hide();
					specNoteError = true;

				}

				return specNoteError;

			}

			$("#specCode").keyup(function() {
				$(this).val($(this).val().toUpperCase());
				validate_specCode();
			});

			$("#specName").keyup(function() {

				validate_specName();
			});

			$("#specNote").keyup(function() {

				validate_specNote();
			});

			$("#specForm").submit(
				function() {
					validate_specCode();
					validate_specName();
					validate_specNote();

					if (specCodeError && specNameError
						& specNoteError) {
						return true;
					} else {
						return false;
					}

				});

		});