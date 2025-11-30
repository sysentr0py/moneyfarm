package com.moneyfarm.sections.certificates.selection.models;

import androidx.constraintlayout.widget.ConstraintLayout;
import com.moneyfarm.domain.KeyEnum;
import com.moneyfarm.i18n.MfSSmithersKey;
import kotlin.Metadata;
import kotlin.enums.EnumEntries;
import kotlin.enums.EnumEntriesKt;

/* JADX WARN: Failed to restore enum class, 'enum' modifier and super class removed */
/* JADX WARN: Unknown enum class pattern. Please report as an issue! */
/* compiled from: GSProductCategoryTab.kt */
@Metadata(d1 = {"\u0000\u001c\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0010\u0010\n\u0000\n\u0002\u0010\u000e\n\u0000\n\u0002\u0018\u0002\n\u0002\b\t\b\u0086\u0081\u0002\u0018\u00002\u00020\u00012\b\u0012\u0004\u0012\u00020\u00000\u0002B\u0019\b\u0002\u0012\u0006\u0010\u0003\u001a\u00020\u0004\u0012\u0006\u0010\u0005\u001a\u00020\u0006¢\u0006\u0004\b\u0007\u0010\bR\u0014\u0010\u0003\u001a\u00020\u0004X\u0096\u0004¢\u0006\b\n\u0000\u001a\u0004\b\t\u0010\nR\u0013\u0010\u0005\u001a\u00020\u0006¢\u0006\n\n\u0002\u0010\f\u001a\u0004\b\u000b\u0010\nj\u0002\b\rj\u0002\b\u000e¨\u0006\u000f"}, d2 = {"Lcom/moneyfarm/sections/certificates/selection/models/GSProductCategoryTab;", "Lcom/moneyfarm/domain/KeyEnum;", "", "key", "", "labelKey", "Lcom/moneyfarm/i18n/MfSSmithersKey;", "<init>", "(Ljava/lang/String;ILjava/lang/String;Ljava/lang/String;)V", "getKey", "()Ljava/lang/String;", "getLabelKey-JxLJQgU", "Ljava/lang/String;", "INCOME", "GROWTH", "app_playStoreRelease"}, k = 1, mv = {2, 2, 0}, xi = ConstraintLayout.LayoutParams.Table.LAYOUT_CONSTRAINT_VERTICAL_CHAINSTYLE)
/* loaded from: classes10.dex */
public final class GSProductCategoryTab implements KeyEnum {
    private static final /* synthetic */ EnumEntries $ENTRIES;
    private static final /* synthetic */ GSProductCategoryTab[] $VALUES;
    private final String key;
    private final String labelKey;
    public static final GSProductCategoryTab INCOME = new GSProductCategoryTab("INCOME", 0, "income", MfSSmithersKey.INSTANCE.m16786getProductSelectionGsCategoryIncomeJxLJQgU());
    public static final GSProductCategoryTab GROWTH = new GSProductCategoryTab("GROWTH", 1, "growth", MfSSmithersKey.INSTANCE.m16785getProductSelectionGsCategoryGrowthJxLJQgU());

    private static final /* synthetic */ GSProductCategoryTab[] $values() {
        return new GSProductCategoryTab[]{INCOME, GROWTH};
    }

    public static EnumEntries<GSProductCategoryTab> getEntries() {
        return $ENTRIES;
    }

    public static GSProductCategoryTab valueOf(String str) {
        return (GSProductCategoryTab) Enum.valueOf(GSProductCategoryTab.class, str);
    }

    public static GSProductCategoryTab[] values() {
        return (GSProductCategoryTab[]) $VALUES.clone();
    }

    private GSProductCategoryTab(String str, int i, String str2, String str3) {
        this.key = str2;
        this.labelKey = str3;
    }

    @Override // com.moneyfarm.domain.KeyEnum
    public String getKey() {
        return this.key;
    }

    /* renamed from: getLabelKey-JxLJQgU, reason: not valid java name and from getter */
    public final String getLabelKey() {
        return this.labelKey;
    }

    static {
        GSProductCategoryTab[] $values = $values();
        $VALUES = $values;
        $ENTRIES = EnumEntriesKt.enumEntries($values);
    }
}
