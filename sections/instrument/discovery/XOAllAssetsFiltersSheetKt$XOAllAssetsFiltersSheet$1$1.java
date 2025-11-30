package com.moneyfarm.sections.instrument.discovery;

import androidx.constraintlayout.widget.ConstraintLayout;
import com.moneyfarm.domain.entities.SortTypeEntity;
import com.moneyfarm.domain.entities.portfolioInstrument.InstrumentsSortFieldEntity;
import kotlin.Metadata;
import kotlin.Unit;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.internal.FunctionReferenceImpl;
import kotlin.jvm.internal.Intrinsics;

/* JADX INFO: Access modifiers changed from: package-private */
/* compiled from: XOAllAssetsFiltersSheet.kt */
@Metadata(k = 3, mv = {2, 2, 0}, xi = ConstraintLayout.LayoutParams.Table.LAYOUT_CONSTRAINT_VERTICAL_CHAINSTYLE)
/* loaded from: classes10.dex */
public final /* synthetic */ class XOAllAssetsFiltersSheetKt$XOAllAssetsFiltersSheet$1$1 extends FunctionReferenceImpl implements Function1<SortTypeEntity<InstrumentsSortFieldEntity>, Unit> {
    /* JADX INFO: Access modifiers changed from: package-private */
    public XOAllAssetsFiltersSheetKt$XOAllAssetsFiltersSheet$1$1(Object obj) {
        super(1, obj, XOAllAssetsFiltersSheetViewModel.class, "selectSort", "selectSort(Lcom/moneyfarm/domain/entities/SortTypeEntity;)V", 0);
    }

    @Override // kotlin.jvm.functions.Function1
    public /* bridge */ /* synthetic */ Unit invoke(SortTypeEntity<InstrumentsSortFieldEntity> sortTypeEntity) {
        invoke2(sortTypeEntity);
        return Unit.INSTANCE;
    }

    /* renamed from: invoke, reason: avoid collision after fix types in other method */
    public final void invoke2(SortTypeEntity<InstrumentsSortFieldEntity> p0) {
        Intrinsics.checkNotNullParameter(p0, "p0");
        ((XOAllAssetsFiltersSheetViewModel) this.receiver).selectSort(p0);
    }
}
