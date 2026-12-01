def convert_excel_json():
    path = "y.xlsx"

    try:
        df = pd.read_excel(path, header=None)
    except Exception as e:
        print(f"Erreur lecture fichier : {e}")
        return
    
    # faut adapter cette logique
    # Récupération des libellés d’emballage depuis la ligne 0, colonnes 2+
    packaging_labels = df.iloc[0, 2:].fillna(method="ffill").tolist()

    # Lecture des données produit à partir de la ligne 6 (i.e. index 6 → 7e ligne du fichier Excel)
    data_df = df.iloc[6:].reset_index(drop=True)

    results = []

    for _, row in data_df.iterrows():
        product_code = str(row.iloc[0]).strip()
        product_name = str(row.iloc[1]).strip()

        for col_idx in range(2, len(row)):
            cell = str(row.iloc[col_idx]).strip().lower()
            if cell == "x":
                emballage = packaging_labels[col_idx - 2]
                results.append({
                    "code": product_code,
                    "nom": product_name,
                    "emballage": emballage
                })

    with open("x.json", "w", encoding="utf-8") as f:
        json.dump(results, f, indent=4, ensure_ascii=False)
