package com.moneyfarm.sections.instrument.discovery;

import androidx.constraintlayout.widget.ConstraintLayout;
import com.moneyfarm.domain.entities.portfolioInstrument.AssetTypeEntity;
import kotlin.Metadata;
import kotlin.Unit;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.internal.FunctionReferenceImpl;

/* compiled from: XOAllAssetsPage.kt */
@Metadata(k = 3, mv = {2, 2, 0}, xi = ConstraintLayout.LayoutParams.Table.LAYOUT_CONSTRAINT_VERTICAL_CHAINSTYLE)
/* loaded from: classes10.dex */
final /* synthetic */ class XOAllAssetsPageKt$XOAllAssetsPage$3$1 extends FunctionReferenceImpl implements Function1<AssetTypeEntity, Unit> {
    /* JADX INFO: Access modifiers changed from: package-private */
    public XOAllAssetsPageKt$XOAllAssetsPage$3$1(Object obj) {
        super(1, obj, XOAllAssetsPageViewModel.class, "selectAssetType", "selectAssetType(Lcom/moneyfarm/domain/entities/portfolioInstrument/AssetTypeEntity;)V", 0);
    }

    @Override // kotlin.jvm.functions.Function1
    public /* bridge */ /* synthetic */ Unit invoke(AssetTypeEntity assetTypeEntity) {
        invoke2(assetTypeEntity);
        return Unit.INSTANCE;
    }

    /* renamed from: invoke, reason: avoid collision after fix types in other method */
    public final void invoke2(AssetTypeEntity assetTypeEntity) {
        ((XOAllAssetsPageViewModel) this.receiver).selectAssetType(assetTypeEntity);
    }
}
