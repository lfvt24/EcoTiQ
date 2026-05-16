<%@ page contentType="text/html;charset=UTF-8" language="java" %>
<!DOCTYPE html>
<html lang="es">
<head>
    <meta charset="UTF-8">
    <meta name="viewport" content="width=device-width, initial-scale=1.0">
    <title>EcoTiQ - Tickets QR para transporte</title>
    <script src="https://cdn.tailwindcss.com"></script>
    <style>
        @import url('https://fonts.googleapis.com/css2?family=Inter:wght@400;500;600;700;800;900&display=swap');

        * {
            font-family: 'Inter', -apple-system, BlinkMacSystemFont, 'Segoe UI', sans-serif;
        }
    </style>
</head>
<body class="min-h-screen bg-slate-50 text-slate-900">
<nav class="bg-white/90 border-b border-emerald-100 sticky top-0 z-50 backdrop-blur-md">
    <div class="max-w-7xl mx-auto px-4 sm:px-6 lg:px-8">
        <div class="flex justify-between items-center h-16 gap-4">
            <a href="${pageContext.request.contextPath}/" class="flex items-center gap-3">
                <img src="${pageContext.request.contextPath}/assets/img/ecotiq-logo.svg"
                     alt="EcoTiQ"
                     class="h-12 w-auto">
            </a>
            <a href="${pageContext.request.contextPath}/ventanilla"
               class="inline-flex items-center rounded-lg bg-gradient-to-r from-emerald-600 to-blue-600 px-5 py-2.5 text-sm font-bold text-white hover:from-emerald-700 hover:to-blue-700">
                Ventanilla
            </a>
        </div>
    </div>
</nav>

<main>
    <section class="max-w-7xl mx-auto px-4 sm:px-6 lg:px-8 py-14 lg:py-20">
        <div class="grid lg:grid-cols-[1fr_0.9fr] gap-10 items-center">
            <div>
                <span class="inline-flex rounded-lg bg-emerald-100 px-4 py-2 text-sm font-bold text-emerald-800">
                    Sistema de Tickets QR para Trole y Ecovia
                </span>
                <h1 class="mt-6 text-4xl sm:text-5xl lg:text-6xl font-black text-slate-950 leading-tight">
                    Venta y control de tickets de transporte con QR único
                </h1>
                <p class="mt-5 text-lg text-slate-600 max-w-2xl">
                    EcoTiQ permite adquirir un ticket con código QR en ventanilla o en línea.
                </p>
            </div>

            <div class="bg-white border border-emerald-100 rounded-lg shadow-sm overflow-hidden">
                <div class="bg-gradient-to-r from-emerald-600 to-blue-600 px-6 py-5 text-white">
                    <p class="text-sm font-semibold opacity-90">Vista previa</p>
                    <h2 class="text-2xl font-black">Te transportas con EcoTiQ</h2>
                </div>
                <div class="p-6">
                    <div class="grid sm:grid-cols-[150px_1fr] gap-5 items-center">
                        <div class="w-36 h-36 rounded-lg bg-white border-[10px] border-white shadow-inner"
                             style="background-image: linear-gradient(90deg, #0f172a 10px, transparent 10px), linear-gradient(#0f172a 10px, transparent 10px); background-size: 24px 24px;">
                        </div>
                        <div>
                            <p class="text-xs uppercase tracking-wide text-slate-500 font-bold">Código QR</p>
                            <p class="font-mono text-sm break-all text-slate-900">ECOTIQ-000000000000-000X0X0X</p>
                            <div class="mt-5 grid grid-cols-2 gap-3 text-sm">
                                <div class="rounded-lg bg-emerald-50 p-3">
                                    <p class="font-bold text-emerald-800">Ruta</p>
                                    <p class="text-slate-700">Ecovia/Trolebus</p>
                                </div>
                                <div class="rounded-lg bg-blue-50 p-3">
                                    <p class="font-bold text-blue-800">Estado</p>
                                    <p class="text-slate-700">DISPONIBLE</p>
                                </div>
                            </div>
                        </div>
                    </div>
                </div>
            </div>
        </div>
    </section>
</main>
</body>
</html>
