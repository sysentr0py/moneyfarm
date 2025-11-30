package com.moneyfarm.sections.instrument.discovery;

import androidx.constraintlayout.widget.ConstraintLayout;
import com.moneyfarm.sections.instrument.discovery.XODiscoveryHomeUIModel;
import java.util.UUID;
import kotlin.Metadata;
import kotlin.Unit;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.internal.FunctionReferenceImpl;
import kotlin.jvm.internal.Intrinsics;

/* JADX INFO: Access modifiers changed from: package-private */
/* compiled from: XODiscoveryHomePage.kt */
@Metadata(k = 3, mv = {2, 2, 0}, xi = ConstraintLayout.LayoutParams.Table.LAYOUT_CONSTRAINT_VERTICAL_CHAINSTYLE)
/* loaded from: classes10.dex */
public final /* synthetic */ class XODiscoveryHomePageKt$XODiscoveryHomePage$2$4$1 extends FunctionReferenceImpl implements Function1<XODiscoveryHomeUIModel.SectionId, Unit> {
    /* JADX INFO: Access modifiers changed from: package-private */
    public XODiscoveryHomePageKt$XODiscoveryHomePage$2$4$1(Object obj) {
        super(1, obj, XODiscoveryHomePageViewModel.class, "reloadSection", "reloadSection-nrCZvp4(Ljava/util/UUID;)V", 0);
    }

    @Override // kotlin.jvm.functions.Function1
    public /* bridge */ /* synthetic */ Unit invoke(XODiscoveryHomeUIModel.SectionId sectionId) {
        m19234invokenrCZvp4(sectionId.getValue());
        return Unit.INSTANCE;
    }

    /* renamed from: invoke-nrCZvp4, reason: not valid java name */
    public final void m19234invokenrCZvp4(UUID p0) {
        Intrinsics.checkNotNullParameter(p0, "p0");
        ((XODiscoveryHomePageViewModel) this.receiver).mo19235reloadSectionnrCZvp4(p0);
    }
}
