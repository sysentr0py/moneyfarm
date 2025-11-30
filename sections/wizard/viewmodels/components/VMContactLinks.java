package com.moneyfarm.sections.wizard.viewmodels.components;

import android.content.Context;
import androidx.constraintlayout.widget.ConstraintLayout;
import androidx.lifecycle.ViewModelKt;
import com.moneyfarm.data.legacy.WizardComponent;
import com.moneyfarm.domain.datasource.UserDataSource;
import com.moneyfarm.ds.delegators.AppRouter;
import com.moneyfarm.sections.contacts.ContactUsBottomSheet;
import com.moneyfarm.sections.dashboard.shared.models.ActionCardRow;
import com.moneyfarm.sections.wizard.WizardManager;
import com.moneyfarm.sections.wizard.viewmodels.VMComponent;
import kotlin.Lazy;
import kotlin.LazyKt;
import kotlin.Metadata;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.internal.Intrinsics;
import kotlinx.coroutines.BuildersKt__Builders_commonKt;
import kotlinx.coroutines.flow.FlowKt;
import kotlinx.coroutines.flow.MutableStateFlow;
import kotlinx.coroutines.flow.StateFlow;
import kotlinx.coroutines.flow.StateFlowKt;

/* compiled from: VMContactLinks.kt */
@Metadata(d1 = {"\u0000V\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000e\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0007\n\u0002\u0018\u0002\n\u0002\b\f\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0010\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\b\u0007\u0018\u00002\u00020\u0001B7\u0012\u0006\u0010\u0002\u001a\u00020\u0003\u0012\u0006\u0010\u0004\u001a\u00020\u0005\u0012\u0006\u0010\u0006\u001a\u00020\u0007\u0012\u0006\u0010\b\u001a\u00020\t\u0012\u0006\u0010\n\u001a\u00020\u000b\u0012\u0006\u0010\f\u001a\u00020\r¢\u0006\u0004\b\u000e\u0010\u000fJ\u000e\u0010(\u001a\u00020)2\u0006\u0010*\u001a\u00020+R\u0011\u0010\n\u001a\u00020\u000b¢\u0006\b\n\u0000\u001a\u0004\b\u0010\u0010\u0011R\u0011\u0010\f\u001a\u00020\r¢\u0006\b\n\u0000\u001a\u0004\b\u0012\u0010\u0013R!\u0010\u0014\u001a\u00020\u00158FX\u0087\u0084\u0002¢\u0006\u0012\n\u0004\b\u001a\u0010\u001b\u0012\u0004\b\u0016\u0010\u0017\u001a\u0004\b\u0018\u0010\u0019R#\u0010\u001c\u001a\u0004\u0018\u00010\u00038FX\u0087\u0084\u0002¢\u0006\u0012\n\u0004\b \u0010\u001b\u0012\u0004\b\u001d\u0010\u0017\u001a\u0004\b\u001e\u0010\u001fR\u0016\u0010!\u001a\n\u0012\u0006\u0012\u0004\u0018\u00010#0\"X\u0082\u0004¢\u0006\u0002\n\u0000R\u0019\u0010$\u001a\n\u0012\u0006\u0012\u0004\u0018\u00010#0%¢\u0006\b\n\u0000\u001a\u0004\b&\u0010'¨\u0006,"}, d2 = {"Lcom/moneyfarm/sections/wizard/viewmodels/components/VMContactLinks;", "Lcom/moneyfarm/sections/wizard/viewmodels/VMComponent;", "keyPrefix", "", "wizardFlowInfo", "Lcom/moneyfarm/sections/wizard/viewmodels/VMComponent$WizardFlowInfo;", "component", "Lcom/moneyfarm/data/legacy/WizardComponent;", "manager", "Lcom/moneyfarm/sections/wizard/WizardManager;", "userDataSource", "Lcom/moneyfarm/domain/datasource/UserDataSource;", "appRouter", "Lcom/moneyfarm/ds/delegators/AppRouter;", "<init>", "(Ljava/lang/String;Lcom/moneyfarm/sections/wizard/viewmodels/VMComponent$WizardFlowInfo;Lcom/moneyfarm/data/legacy/WizardComponent;Lcom/moneyfarm/sections/wizard/WizardManager;Lcom/moneyfarm/domain/datasource/UserDataSource;Lcom/moneyfarm/ds/delegators/AppRouter;)V", "getUserDataSource", "()Lcom/moneyfarm/domain/datasource/UserDataSource;", "getAppRouter", "()Lcom/moneyfarm/ds/delegators/AppRouter;", "paramContext", "Lcom/moneyfarm/sections/contacts/ContactUsBottomSheet$Holder;", "getParamContext$annotations", "()V", "getParamContext", "()Lcom/moneyfarm/sections/contacts/ContactUsBottomSheet$Holder;", "paramContext$delegate", "Lkotlin/Lazy;", "paramReason", "getParamReason$annotations", "getParamReason", "()Ljava/lang/String;", "paramReason$delegate", "_uiStateFlow", "Lkotlinx/coroutines/flow/MutableStateFlow;", "Lcom/moneyfarm/sections/dashboard/shared/models/ActionCardRow;", "uiStateFlow", "Lkotlinx/coroutines/flow/StateFlow;", "getUiStateFlow", "()Lkotlinx/coroutines/flow/StateFlow;", "fetchConsultant", "", "context", "Landroid/content/Context;", "app_playStoreRelease"}, k = 1, mv = {2, 2, 0}, xi = ConstraintLayout.LayoutParams.Table.LAYOUT_CONSTRAINT_VERTICAL_CHAINSTYLE)
/* loaded from: classes11.dex */
public final class VMContactLinks extends VMComponent {
    public static final int $stable = 8;
    private final MutableStateFlow<ActionCardRow> _uiStateFlow;
    private final AppRouter appRouter;

    /* renamed from: paramContext$delegate, reason: from kotlin metadata */
    private final Lazy paramContext;

    /* renamed from: paramReason$delegate, reason: from kotlin metadata */
    private final Lazy paramReason;
    private final StateFlow<ActionCardRow> uiStateFlow;
    private final UserDataSource userDataSource;

    public static /* synthetic */ void getParamContext$annotations() {
    }

    public static /* synthetic */ void getParamReason$annotations() {
    }

    public final AppRouter getAppRouter() {
        return this.appRouter;
    }

    public final UserDataSource getUserDataSource() {
        return this.userDataSource;
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public VMContactLinks(String keyPrefix, VMComponent.WizardFlowInfo wizardFlowInfo, WizardComponent component, WizardManager manager, UserDataSource userDataSource, AppRouter appRouter) {
        super(keyPrefix, wizardFlowInfo, component, manager);
        Intrinsics.checkNotNullParameter(keyPrefix, "keyPrefix");
        Intrinsics.checkNotNullParameter(wizardFlowInfo, "wizardFlowInfo");
        Intrinsics.checkNotNullParameter(component, "component");
        Intrinsics.checkNotNullParameter(manager, "manager");
        Intrinsics.checkNotNullParameter(userDataSource, "userDataSource");
        Intrinsics.checkNotNullParameter(appRouter, "appRouter");
        this.userDataSource = userDataSource;
        this.appRouter = appRouter;
        this.paramContext = LazyKt.lazy(new Function0() { // from class: com.moneyfarm.sections.wizard.viewmodels.components.VMContactLinks$$ExternalSyntheticLambda0
            @Override // kotlin.jvm.functions.Function0
            public final Object invoke() {
                ContactUsBottomSheet.Holder paramContext_delegate$lambda$0;
                paramContext_delegate$lambda$0 = VMContactLinks.paramContext_delegate$lambda$0(VMContactLinks.this);
                return paramContext_delegate$lambda$0;
            }
        });
        this.paramReason = LazyKt.lazy(new Function0() { // from class: com.moneyfarm.sections.wizard.viewmodels.components.VMContactLinks$$ExternalSyntheticLambda1
            @Override // kotlin.jvm.functions.Function0
            public final Object invoke() {
                String paramReason_delegate$lambda$1;
                paramReason_delegate$lambda$1 = VMContactLinks.paramReason_delegate$lambda$1(VMContactLinks.this);
                return paramReason_delegate$lambda$1;
            }
        });
        MutableStateFlow<ActionCardRow> MutableStateFlow = StateFlowKt.MutableStateFlow(null);
        this._uiStateFlow = MutableStateFlow;
        this.uiStateFlow = FlowKt.asStateFlow(MutableStateFlow);
    }

    public final ContactUsBottomSheet.Holder getParamContext() {
        return (ContactUsBottomSheet.Holder) this.paramContext.getValue();
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final ContactUsBottomSheet.Holder paramContext_delegate$lambda$0(VMContactLinks vMContactLinks) {
        ContactUsBottomSheet.Holder.Companion companion = ContactUsBottomSheet.Holder.INSTANCE;
        Object param = vMContactLinks.getParam("context");
        return companion.mapFromKey(param instanceof String ? (String) param : null);
    }

    public final String getParamReason() {
        return (String) this.paramReason.getValue();
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final String paramReason_delegate$lambda$1(VMContactLinks vMContactLinks) {
        Object param = vMContactLinks.getParam("reason");
        if (param instanceof String) {
            return (String) param;
        }
        return null;
    }

    public final StateFlow<ActionCardRow> getUiStateFlow() {
        return this.uiStateFlow;
    }

    public final void fetchConsultant(Context context) {
        Intrinsics.checkNotNullParameter(context, "context");
        BuildersKt__Builders_commonKt.launch$default(ViewModelKt.getViewModelScope(this), null, null, new VMContactLinks$fetchConsultant$1(this, context, null), 3, null);
    }
}
