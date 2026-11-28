
document.addEventListener("DOMContentLoaded", function () {

    // Megyénkénti statisztika
    new Chart(document.getElementById("megyeChart"), {

        type: "bar",

        data: {
            labels: megyeStatisztika.map(item => item.label),

            datasets: [{
                label: "Szélerőművek száma",
                data: megyeStatisztika.map(item => item.value),
                backgroundColor: "rgba(25, 135, 84, 0.75)",
                borderColor: "#198754",
                borderWidth: 1,
                borderRadius: 5
            }]
        },

        options: {
            responsive: true,
            maintainAspectRatio: false,

            plugins: {
                legend: {
                    display: false
                }
            },

            scales: {
                y: {
                    beginAtZero: true,

                    title: {
                        display: true,
                        text: "Darabszám (db)"
                    },

                    ticks: {
                        precision: 0
                    }
                }
            }
        }
    });


    // Régiónkénti statisztika
    new Chart(document.getElementById("regioChart"), {

        type: "doughnut",

        data: {
            labels: regioStatisztika.map(item => item.label),

            datasets: [{
                label: "Szélerőművek száma",
                data: regioStatisztika.map(item => item.value),

                backgroundColor: [
                    "#198754",
                    "#0d6efd",
                    "#ffc107",
                    "#dc3545",
                    "#6f42c1",
                    "#0dcaf0",
                    "#fd7e14"
                ],

                borderColor: "#ffffff",
                borderWidth: 2,
                hoverOffset: 8
            }]
        },

        options: {
            responsive: true,
            maintainAspectRatio: false,
            cutout: "60%",

            plugins: {
                legend: {
                    position: "bottom"
                },

                tooltip: {
                    callbacks: {
                        label: function (context) {

                            const value = context.raw;

                            const total = context.dataset.data.reduce(
                                (sum, item) => sum + item, 0
                            );

                            const percentage = total > 0
                                ? (value / total * 100).toFixed(1)
                                : "0.0";

                            return context.label + ": "
                                + value + " db ("
                                + percentage + "%)";
                        }
                    }
                }
            }
        }
    });


    // Évenkénti statisztika
    new Chart(document.getElementById("evChart"), {

        type: "line",

        data: {
            labels: evStatisztika.map(item => item.label),

            datasets: [{
                label: "Telepített szélerőművek",
                data: evStatisztika.map(item => item.value),

                borderColor: "#198754",
                backgroundColor: "rgba(25, 135, 84, 0.15)",

                borderWidth: 3,
                pointRadius: 5,
                pointHoverRadius: 8,

                pointBackgroundColor: "#198754",

                fill: true,
                tension: 0
            }]
        },

        options: {
            responsive: true,
            maintainAspectRatio: false,

            plugins: {
                legend: {
                    display: false
                }
            },

            scales: {
                y: {
                    beginAtZero: true,

                    title: {
                        display: true,
                        text: "Darabszám (db)"
                    },

                    ticks: {
                        precision: 0
                    }
                },

                x: {
                    type: "linear",

                    title: {
                        display: true,
                        text: "Telepítés éve"
                    },

                    ticks: {
                        precision: 0
                    }
                }
            }
        }
    });

});
