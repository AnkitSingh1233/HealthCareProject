

function uploadFile() {
    var file = document.getElementById("fileOb");
    var form = new FormData();
    form.append("image", file.files[0]);
    var input = {
        url: 'https://api.imgbb.com/1/upload?key=59f07fc587286596c97ab61c5ea860bd',
        method: 'POST',
        timeout: 0,
        processData: false,
        mimeType: "multipart/form-data",
        contentType: false,
        data: form


    };

    $.ajax(input).done(function (response) {

        var job = JSON.parse(response);
    
        $("#photoLoc").val(job.data.url);
    });



}
