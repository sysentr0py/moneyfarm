package com.moneyfarm.sections.wizard.pages;

import android.app.Activity;
import androidx.constraintlayout.widget.ConstraintLayout;
import com.moneyfarm.core.facilities.tracking.TrackableScreen;
import com.moneyfarm.data.legacy.Wizard;
import com.moneyfarm.fragments.AbsPagerWrapperFragment;
import com.moneyfarm.sections.wizard.WizardFlowActivity;
import com.moneyfarm.sections.wizard.WizardManager;
import kotlin.Metadata;
import kotlin.Unit;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.internal.Intrinsics;

/* compiled from: StarterPage.kt */
@Metadata(d1 = {"\u00006\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0005\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000e\n\u0002\b\u0005\n\u0002\u0010\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\u0010\u000b\n\u0000\b\u0007\u0018\u00002\u00020\u0001B\u000f\u0012\u0006\u0010\u0002\u001a\u00020\u0003¢\u0006\u0004\b\u0004\u0010\u0005J\b\u0010\b\u001a\u00020\tH\u0016J\n\u0010\n\u001a\u0004\u0018\u00010\u000bH\u0016J\n\u0010\f\u001a\u0004\u0018\u00010\u000bH\u0014J\n\u0010\r\u001a\u0004\u0018\u00010\u000bH\u0014J\n\u0010\u000e\u001a\u0004\u0018\u00010\u000bH\u0014J\n\u0010\u000f\u001a\u0004\u0018\u00010\u000bH\u0016J$\u0010\u0010\u001a\u00020\u00112\u0006\u0010\u0012\u001a\u00020\u00132\u0012\u0010\u0014\u001a\u000e\u0012\u0004\u0012\u00020\u0016\u0012\u0004\u0012\u00020\u00110\u0015H\u0016R\u0011\u0010\u0002\u001a\u00020\u0003¢\u0006\b\n\u0000\u001a\u0004\b\u0006\u0010\u0007¨\u0006\u0017"}, d2 = {"Lcom/moneyfarm/sections/wizard/pages/StarterPage;", "Lcom/moneyfarm/sections/wizard/pages/AbsPage;", "type", "Lcom/moneyfarm/data/legacy/Wizard$Type;", "<init>", "(Lcom/moneyfarm/data/legacy/Wizard$Type;)V", "getType", "()Lcom/moneyfarm/data/legacy/Wizard$Type;", "getTrackableScreen", "Lcom/moneyfarm/core/facilities/tracking/TrackableScreen;", "getTitle", "", "getHeaderTitle", "getHeaderSubtitle", "getHeaderCaption", "getBtnContinueLabel", "executeFunction", "", "activity", "Landroid/app/Activity;", "callback", "Lkotlin/Function1;", "", "app_playStoreRelease"}, k = 1, mv = {2, 2, 0}, xi = ConstraintLayout.LayoutParams.Table.LAYOUT_CONSTRAINT_VERTICAL_CHAINSTYLE)
/* loaded from: classes11.dex */
public final class StarterPage extends AbsPage {
    public static final int $stable = 8;
    private final Wizard.Type type;

    @Override // com.moneyfarm.fragments.AbsPagerFragment
    public String getBtnContinueLabel() {
        return null;
    }

    @Override // com.moneyfarm.fragments.AbsPagerFragment
    protected String getHeaderCaption() {
        return null;
    }

    @Override // com.moneyfarm.fragments.AbsPagerFragment
    protected String getHeaderSubtitle() {
        return null;
    }

    @Override // com.moneyfarm.fragments.AbsPagerFragment
    protected String getHeaderTitle() {
        return null;
    }

    @Override // com.moneyfarm.sections.wizard.pages.AbsPage, com.moneyfarm.fragments.AbsPagerFragment
    public String getTitle() {
        return null;
    }

    public StarterPage(Wizard.Type type) {
        Intrinsics.checkNotNullParameter(type, "type");
        this.type = type;
    }

    public final Wizard.Type getType() {
        return this.type;
    }

    @Override // com.moneyfarm.core.facilities.tracking.ITrackableScreen
    public TrackableScreen getTrackableScreen() {
        return TrackableScreen.UnknownScreen;
    }

    @Override // com.moneyfarm.fragments.AbsPagerFragment
    public void executeFunction(Activity activity, Function1<? super Boolean, Unit> callback) {
        Intrinsics.checkNotNullParameter(activity, "activity");
        Intrinsics.checkNotNullParameter(callback, "callback");
        WizardManager manager = getManager();
        AbsPagerWrapperFragment parent = getParent();
        Intrinsics.checkNotNull(parent, "null cannot be cast to non-null type com.moneyfarm.sections.wizard.WizardFlowActivity.WizardFlowFragment");
        Wizard.Type type = this.type;
        AbsPagerWrapperFragment parent2 = getParent();
        Intrinsics.checkNotNull(parent2, "null cannot be cast to non-null type com.moneyfarm.sections.wizard.WizardFlowActivity.WizardFlowFragment");
        manager.start((WizardFlowActivity.WizardFlowFragment) parent, type, ((WizardFlowActivity.WizardFlowFragment) parent2).getQueryParams());
    }
}
