(function() {
    var placesAutocomplete = places({
      appId: 'plQ4P1ZY8JUZ',
      apiKey: 'bc14d56a6d158cbec4cdf98c18aced26',
      container: document.querySelector('#address'),
      templates: {
        value: function(suggestion) {
          return suggestion.name;
        }
      }
    }).configure({
      type: 'address'
    });
    placesAutocomplete.on('change', function resultSelected(e) {
      document.querySelector('#state').value = e.suggestion.administrative || '';
      document.querySelector('#city').value = e.suggestion.city || '';
      document.querySelector('#zip').value = e.suggestion.postcode || '';
    });
  })();