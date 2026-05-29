<%@ page contentType="text/html;charset=UTF-8" language="java" %>
<%@ taglib prefix="c" uri="jakarta.tags.core" %>
<!DOCTYPE html>
<html lang="es">
<head>
    <meta charset="UTF-8">
    <meta name="viewport" content="width=device-width, initial-scale=1.0">
    <title>EcoTiQ - Venta en ventanilla</title>
    <script src="https://cdn.tailwindcss.com"></script>
    <style>
        @import url('https://fonts.googleapis.com/css2?family=Inter:wght@400;500;600;700;800&display=swap');

        * {
            font-family: 'Inter', -apple-system, BlinkMacSystemFont, 'Segoe UI', sans-serif;
        }

        .qr-preview {
            background:
                    linear-gradient(90deg, #0f172a 10px, transparent 10px) 0 0 / 24px 24px,
                    linear-gradient(#0f172a 10px, transparent 10px) 0 0 / 24px 24px,
                    #ffffff;
            border: 12px solid #ffffff;
            box-shadow: inset 0 0 0 1px #cbd5e1;
        }

        .qr-image {
            image-rendering: pixelated;
        }

        @media print {
            .no-print {
                display: none !important;
            }

            body {
                background: #ffffff !important;
            }

            .print-ticket {
                box-shadow: none !important;
                border: 1px solid #0f766e !important;
            }
        }
    </style>
</head>
<body class="min-h-screen bg-slate-50 text-slate-900">
<header class="no-print bg-white/90 border-b border-emerald-100 sticky top-0 z-20 backdrop-blur-md">
    <div class="max-w-6xl mx-auto px-4 sm:px-6 py-4 flex items-center justify-between gap-4">
        <a href="${pageContext.request.contextPath}/" class="flex items-center gap-3">
            <img src="${pageContext.request.contextPath}/assets/img/ecotiq-logo.svg"
                 alt="EcoTiQ"
                 class="h-14 w-auto">
        </a>
        <span class="hidden sm:inline-flex px-3 py-2 rounded-lg bg-blue-50 text-blue-700 text-sm font-semibold">
            Ventanilla
        </span>
    </div>
</header>

<main class="max-w-6xl mx-auto px-4 sm:px-6 py-8 lg:py-12">
    <section class="grid lg:grid-cols-[1fr_0.95fr] gap-8 items-start">
        <div class="no-print">
            <div class="mb-8">
                <h1 class="text-3xl sm:text-4xl font-extrabold text-slate-950 mt-2">Venta de ticket en ventanilla</h1>
                <p class="text-slate-600 mt-3 max-w-2xl">
                    Registra la venta física, genera un código QR único y deja el ticket almacenado para su posterior validación.
                </p>
            </div>

            <c:if test="${not empty error}">
                <div class="mb-5 rounded-lg border border-red-200 bg-red-50 px-4 py-3 text-red-700 font-medium">
                    ${error}
                </div>
            </c:if>

            <c:if test="${not empty success}">
                <div class="mb-5 rounded-lg border border-emerald-200 bg-emerald-50 px-4 py-3 text-emerald-800 font-medium">
                    ${success}
                </div>
            </c:if>

            <form action="${pageContext.request.contextPath}/ventanilla" method="post"
                  class="bg-white border border-slate-200 rounded-lg shadow-sm p-5 sm:p-6 space-y-5">
                <div>
                    <label for="operador" class="block text-sm font-bold text-slate-700 mb-2">Operador de ventanilla</label>
                    <input id="operador" name="operador" type="text" value="EcoTiQ" readonly required
                           class="w-full rounded-lg border border-slate-300 bg-slate-100 px-4 py-3 text-slate-600 outline-none cursor-not-allowed"
                           placeholder="EcoTiQ">

                </div>

                <div>
                    <label for="nombrePasajero" class="block text-sm font-bold text-slate-700 mb-2">Pasajero</label>
                    <input id="nombrePasajero" name="nombrePasajero" type="text" value="${nombrePasajero}"
                           class="w-full rounded-lg border border-slate-300 px-4 py-3 outline-none focus:border-emerald-500 focus:ring-4 focus:ring-emerald-100"
                           placeholder="Consumidor final">
                </div>

                <div class="grid sm:grid-cols-2 gap-4">
                    <div>
                        <label for="ruta" class="block text-sm font-bold text-slate-700 mb-2">Ruta</label>
                        <select id="ruta" name="ruta" required
                                oninvalid="this.setCustomValidity('Seleccione una ruta de la lista')"
                                oninput="this.setCustomValidity('')"
                                class="w-full rounded-lg border border-slate-300 px-4 py-3 outline-none focus:border-blue-500 focus:ring-4 focus:ring-blue-100">
                            <option value="">Seleccione una ruta</option>
                            <option value="Trolebus" ${ruta == 'Trolebus' ? 'selected' : ''}>Trolebus</option>
                            <option value="Ecovia" ${ruta == 'Ecovia' ? 'selected' : ''}>Ecovia</option>
                        </select>
                    </div>

                    <div>
                        <label for="precio" class="block text-sm font-bold text-slate-700 mb-2">Tarifa</label>
                        <select id="precio" name="precio" required
                                oninvalid="this.setCustomValidity('Seleccione una tarifa de la lista')"
                                oninput="this.setCustomValidity('')"
                                class="w-full rounded-lg border border-slate-300 px-4 py-3 outline-none focus:border-blue-500 focus:ring-4 focus:ring-blue-100">
                            <option value="">Seleccione una tarifa</option>
                            <option value="0.35" ${precio == '0.35' ? 'selected' : ''}>Tarifa Normal $0.35</option>
                            <option value="0.17" ${precio == '0.17' ? 'selected' : ''}>Tarifa Reducida $0.17</option>
                        </select>
                    </div>
                </div>

                <button type="submit"
                        class="w-full sm:w-auto inline-flex justify-center items-center rounded-lg bg-gradient-to-r from-emerald-600 to-blue-600 px-6 py-3 text-white font-bold shadow-sm hover:from-emerald-700 hover:to-blue-700">
                    Registrar venta y generar QR
                </button>
            </form>
        </div>

        <aside class="print-ticket bg-white border border-emerald-100 rounded-lg shadow-sm overflow-hidden">
            <div class="bg-gradient-to-r from-emerald-600 to-blue-600 px-5 py-4 text-white">
                <p class="text-sm font-semibold opacity-90">Ticket físico</p>
                <h2 class="text-2xl font-extrabold">Te transportas con EcoTiQ</h2>
            </div>

            <c:choose>
                <c:when test="${not empty ticket}">
                    <div class="p-5 sm:p-6">
                        <div class="flex items-start justify-between gap-4 mb-5">
                            <div>
                                <p class="text-xs uppercase tracking-wide text-slate-500 font-bold">Ticket #${ticket.id}</p>
                                <p class="text-lg font-extrabold text-slate-950">${ticket.ruta}</p>
                                <p class="text-sm text-slate-500">Estado: ${ticket.estado}</p>
                            </div>
                            <span class="px-3 py-1 rounded-lg bg-emerald-100 text-emerald-800 text-sm font-bold">
                                $${ticket.precio}
                            </span>
                        </div>

                        <div class="grid sm:grid-cols-[160px_1fr] gap-5 items-center">
                            <img src="${qrCodeDataUri}"
                                 alt="Codigo QR ${ticket.codigoQr}"
                                 class="qr-image w-40 h-40 rounded-lg border border-slate-200 bg-white p-2">
                            <div class="space-y-3">
                                <div>
                                    <p class="text-xs text-slate-500 font-bold uppercase">Codigo QR</p>
                                    <p class="break-all text-sm font-mono text-slate-900">${ticket.codigoQr}</p>
                                </div>
                                <div>
                                    <p class="text-xs text-slate-500 font-bold uppercase">Pasajero</p>
                                    <p class="text-sm text-slate-900">${empty ticket.nombrePasajero ? 'Consumidor final' : ticket.nombrePasajero}</p>
                                </div>
                                <div>
                                    <p class="text-xs text-slate-500 font-bold uppercase">Operador</p>
                                    <p class="text-sm text-slate-900">${ticket.operador}</p>
                                </div>
                            </div>
                        </div>

                        <div class="no-print mt-6 flex flex-wrap gap-3">
                            <button type="button" onclick="window.print()"
                                    class="inline-flex rounded-lg bg-slate-950 px-5 py-3 text-white font-bold hover:bg-slate-800">
                                Imprimir ticket
                            </button>
                            <!--<a href="${pageContext.request.contextPath}/ventanilla"
                               class="inline-flex rounded-lg border border-slate-300 px-5 py-3 font-bold text-slate-700 hover:border-emerald-500 hover:text-emerald-700">
                                Nueva venta
                            </a>-->
                        </div>
                    </div>
                </c:when>
                <c:otherwise>
                    <div class="p-6 text-center">
                        <div class="qr-preview w-44 h-44 rounded-lg mx-auto opacity-30"></div>
                        <h2 class="text-xl font-extrabold text-slate-950 mt-5">El ticket aparecerá aquí</h2>
                        <p class="text-slate-500 mt-2">
                            EcoTiQ mostrará el ticket con su código QR único.
                        </p>
                    </div>
                </c:otherwise>
            </c:choose>
        </aside>
    </section>
</main>
</body>
</html>
