export interface IAsiento {
  id?: number;
  clase?: string;
  disponibilidad?: boolean;
  numero?: string;
}

export const defaultValue: Readonly<IAsiento> = {
  disponibilidad: false,
};
