import dayjs from 'dayjs';

export interface IPasajero {
  id?: number;
  nombre?: string | null;
  apellido?: string | null;
  telefono?: string | null;
  fechaNacimiento?: dayjs.Dayjs | null;
}

export const defaultValue: Readonly<IPasajero> = {};
