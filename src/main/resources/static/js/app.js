function deleteCompte(rib) {
    swal({
        title: "Supprimer ce compte?",
        text: "Cette action est irréversible!",
        icon: "warning",
        buttons: true,
        dangerMode: true,
    }).then((willDelete) => {
        if (willDelete) {
            $.ajax({
                url: '/comptes/delete',
                type: 'POST',
                data: { rib: rib },
                success: function () {
                    $('#' + rib).remove();
                    swal('Compte supprimé', { icon: 'success' });
                },
                error: function () {
                    swal('Erreur serveur', { icon: 'error' });
                }
            });
        }
    });
}

function deleteClient(id) {
    swal({
        title: "Supprimer ce client?",
        text: "Cette action supprimera aussi ses comptes!",
        icon: "warning",
        buttons: true,
        dangerMode: true,
    }).then((willDelete) => {
        if (willDelete) {
            $.ajax({
                url: '/clients/delete',
                type: 'POST',
                data: { id: id },
                success: function () {
                    $('#client-' + id).remove();
                    swal('Client supprimé', { icon: 'success' });
                },
                error: function () {
                    swal('Erreur serveur', { icon: 'error' });
                }
            });
        }
    });
}

$(function() {
    // autocomplete for client selection on comptes form
    $('#client_label').autocomplete({
        source: function(request, response) {
            $.getJSON('/clients/search', { term: request.term }, function(data) {
                response($.map(data, function(item) {
                    return { label: item.nom + ' ' + item.prenom, value: item.id };
                }));
            });
        },
        minLength: 1,
        select: function(event, ui) {
            $('#client_label').val(ui.item.label);
            $('#clientId').val(ui.item.value);
            return false;
        }
    });
});
