import apiClient from "./axios";

// Tipo simple para el monto estimado (el backend ya no espera tipo/adjuntos desde el front)
export interface SolicitudFinanciamientoBody {
  montoEstimado: number;
}

export interface FinancingRequestPayload {
  originId: number;
  requestAmount: number;
  name: string;
  reason: string;
  requestDate: string; // YYYY-MM-DD
  email?: string;
  priorityId?: number;
}

export const financiamientoService = {
  async solicitarFinanciamiento(
    idSolicitud: number,
    body: SolicitudFinanciamientoBody
  ) {
    console.log("Enviando solicitud de financiamiento:", {
      url: `/api/mantenimiento/solicitudes/${idSolicitud}/financiamiento`,
      body,
    });
    const response = await apiClient.post(
      `/api/mantenimiento/solicitudes/${idSolicitud}/financiamiento`,
      body
    );
    return response.data;
  },

  async solicitarFinanciamientoAdvanced(
    idSolicitud: number,
    payload: FinancingRequestPayload
  ) {
    const url = `/api/mantenimiento/solicitudes/${idSolicitud}/financiamiento`;
    try {
      console.log(
        "Enviando payload avanzado de financiamiento:",
        url,
        JSON.stringify(payload)
      );
      const response = await apiClient.post(url, payload);
      console.log("Respuesta del backend (financiamiento):", response.data);
      return response.data;
    } catch (err: unknown) {
      interface ErrWithResponse {
        response?: { status?: number; data?: unknown };
      }
      const r = (err as ErrWithResponse).response;
      console.error("Error en POST financiamiento:", r?.status, r?.data ?? err);
      throw err;
    }
  },

  async getAllFinancingRequests() {
    const url = "/api/mantenimiento/solicitudes/financiamiento/todas";
    const response = await apiClient.get(url);
    console.debug(`GET ${url} response:`, response.data);
    return response.data;
  },
  async sincronizarEstadoFinanciero(idSolicitud: number) {
    const url = `/api/mantenimiento/solicitudes/${idSolicitud}/sincronizar-financiamiento`;
    try {
      const response = await apiClient.put(url);
      console.info(
        `Estado financiero sincronizado para solicitud ${idSolicitud}`
      );
      return response.status;
    } catch (err: unknown) {
      interface ErrWithResponse {
        response?: { status?: number; data?: unknown };
      }
      const r = (err as ErrWithResponse).response;
      console.error(
        "Error al sincronizar estado financiero:",
        r?.status,
        r?.data ?? err
      );
      throw err;
    }
  },
};
