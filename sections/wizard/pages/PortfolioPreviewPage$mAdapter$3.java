package com.moneyfarm.sections.wizard.pages;

import androidx.constraintlayout.widget.ConstraintLayout;
import com.moneyfarm.data.legacy.WizardNotification;
import java.util.List;
import kotlin.Metadata;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.internal.FunctionReferenceImpl;

/* JADX INFO: Access modifiers changed from: package-private */
/* compiled from: PortfolioPreviewPage.kt */
@Metadata(k = 3, mv = {2, 2, 0}, xi = ConstraintLayout.LayoutParams.Table.LAYOUT_CONSTRAINT_VERTICAL_CHAINSTYLE)
/* loaded from: classes11.dex */
public final /* synthetic */ class PortfolioPreviewPage$mAdapter$3 extends FunctionReferenceImpl implements Function0<List<? extends WizardNotification>> {
    /* JADX INFO: Access modifiers changed from: package-private */
    public PortfolioPreviewPage$mAdapter$3(Object obj) {
        super(0, obj, PortfolioPreviewPage.class, "getWizardNotifications", "getWizardNotifications()Ljava/util/List;", 0);
    }

    @Override // kotlin.jvm.functions.Function0
    public final List<? extends WizardNotification> invoke() {
        List<? extends WizardNotification> wizardNotifications;
        wizardNotifications = ((PortfolioPreviewPage) this.receiver).getWizardNotifications();
        return wizardNotifications;
    }
}
