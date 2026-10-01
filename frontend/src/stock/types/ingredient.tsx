export type StockStatus =
  | 'IN_STOCK'
  | 'LOW_STOCK'
  | 'OUT_OF_STOCK';

export interface Ingredient
{
  id: number;
  name: string;
  category: string;
  supplier: string;
  quantity: number;
  price: number;
  minimumStock: number;
  unit: string;
  stockStatus: StockStatus;
};

export interface IngredientPage {
  content: Ingredient[];
  totalPages: number;
  totalElements: number;
  number: number;
  size: number;
}
