package com.moneyfarm.sections.wizard;

import androidx.constraintlayout.widget.ConstraintLayout;
import com.iceteck.silicompressorr.FileUtils;
import com.moneyfarm.core.facilities.tracking.TrackableEvent;
import com.moneyfarm.core.utils.JSON;
import com.moneyfarm.core.utils.MfAlertUtils;
import com.moneyfarm.data.legacy.Wizard;
import com.moneyfarm.data.legacy.WizardAction;
import com.moneyfarm.data.legacy.WizardBreadcrumb;
import com.moneyfarm.data.legacy.WizardCallback;
import com.moneyfarm.data.legacy.WizardEntryPoint;
import com.moneyfarm.data.legacy.WizardStep;
import com.moneyfarm.data.network.client.MfClientManager;
import com.moneyfarm.data.network.model.MfError;
import com.moneyfarm.i18n.MfS;
import com.moneyfarm.i18n.MfSParam;
import com.moneyfarm.sections.wizard.WizardFlowActivity;
import com.moneyfarm.sections.wizard.pages.AbsPage;
import com.onfido.android.sdk.capture.internal.analytics.inhouse.domain.AnalyticsPropertyKeys;
import io.sentry.protocol.Response;
import java.util.List;
import java.util.Map;
import java.util.Set;
import kotlin.Metadata;
import kotlin.TuplesKt;
import kotlin.Unit;
import kotlin.collections.CollectionsKt;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.internal.Intrinsics;
import okhttp3.ResponseBody;
import org.json.JSONArray;
import org.json.JSONObject;

/* compiled from: WizardManager.kt */
@Metadata(d1 = {"\u0000\u001d\n\u0000\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0000*\u0001\u0000\b\n\u0018\u00002\n\u0012\u0006\u0012\u0004\u0018\u00010\u00020\u0001J\u0012\u0010\u0003\u001a\u00020\u00042\b\u0010\u0005\u001a\u0004\u0018\u00010\u0002H\u0016J\u0012\u0010\u0006\u001a\u00020\u00042\b\u0010\u0007\u001a\u0004\u0018\u00010\bH\u0016¨\u0006\t"}, d2 = {"com/moneyfarm/sections/wizard/WizardManager$handleAction$handleCallback$invokeCallback$mfCallback$1", "Lcom/moneyfarm/data/network/client/MfClientManager$MFCallback;", "Lokhttp3/ResponseBody;", "onResponse", "", Response.TYPE, "onFailure", "error", "Lcom/moneyfarm/data/network/model/MfError;", "app_playStoreRelease"}, k = 1, mv = {2, 2, 0}, xi = ConstraintLayout.LayoutParams.Table.LAYOUT_CONSTRAINT_VERTICAL_CHAINSTYLE)
/* loaded from: classes11.dex */
public final class WizardManager$handleAction$handleCallback$invokeCallback$mfCallback$1 implements MfClientManager.MFCallback<ResponseBody> {
    final /* synthetic */ WizardAction $action;
    final /* synthetic */ Map<String, String> $additionalParams;
    final /* synthetic */ List<WizardBreadcrumb> $breadcrumb;
    final /* synthetic */ WizardCallback $callback;
    final /* synthetic */ int $callbackIndex;
    final /* synthetic */ List<WizardCallback> $callbacks;
    final /* synthetic */ boolean $isNext;
    final /* synthetic */ WizardFlowActivity.WizardFlowFragment $parent;
    final /* synthetic */ Map<String, String> $queryParams;
    final /* synthetic */ WizardEntryPoint $start;
    final /* synthetic */ WizardStep $step;
    final /* synthetic */ Wizard.Type $wizard;
    final /* synthetic */ WizardManager this$0;

    /* JADX INFO: Access modifiers changed from: package-private */
    public WizardManager$handleAction$handleCallback$invokeCallback$mfCallback$1(WizardCallback wizardCallback, WizardManager wizardManager, WizardFlowActivity.WizardFlowFragment wizardFlowFragment, boolean z, Wizard.Type type, WizardStep wizardStep, int i, List<WizardCallback> list, WizardAction wizardAction, WizardEntryPoint wizardEntryPoint, List<WizardBreadcrumb> list2, Map<String, String> map, Map<String, String> map2) {
        this.$callback = wizardCallback;
        this.this$0 = wizardManager;
        this.$parent = wizardFlowFragment;
        this.$isNext = z;
        this.$wizard = type;
        this.$step = wizardStep;
        this.$callbackIndex = i;
        this.$callbacks = list;
        this.$action = wizardAction;
        this.$start = wizardEntryPoint;
        this.$breadcrumb = list2;
        this.$queryParams = map;
        this.$additionalParams = map2;
    }

    @Override // com.moneyfarm.data.network.client.MfClientManager.MFCallback
    public void onResponse(ResponseBody response) {
        String str;
        JSONArray jSONArray;
        Set set;
        Set set2;
        if (response == null || (str = response.string()) == null) {
            str = "";
        }
        String id = this.$callback.getId();
        if (id != null) {
            Wizard.Type type = this.$wizard;
            WizardStep wizardStep = this.$step;
            WizardManager.handleAction$handleCallback$invokeCallback$handleCallbackResponse(this.this$0, str, type.getKey() + FileUtils.HIDDEN_PREFIX + wizardStep.getId() + FileUtils.HIDDEN_PREFIX + id);
        }
        try {
            jSONArray = JSON.INSTANCE.optJSONArray(new JSONObject(str), AnalyticsPropertyKeys.WARNINGS);
        } catch (Exception unused) {
            jSONArray = new JSONArray();
        }
        StringBuilder sb = new StringBuilder();
        int length = jSONArray.length();
        for (int i = 0; i < length; i++) {
            Object obj = jSONArray.get(i);
            String str2 = obj instanceof String ? (String) obj : null;
            if (str2 != null) {
                set = this.this$0.mNotifiedWarnings;
                if (!set.contains(str2)) {
                    set2 = this.this$0.mNotifiedWarnings;
                    set2.add(str2);
                    if (sb.length() > 0) {
                        sb.append("\n\n");
                    }
                    sb.append(MfS.INSTANCE.smithers("wizard.common.submission_warning." + str2, new MfSParam[0]));
                }
            }
        }
        if (sb.length() > 0) {
            WizardManager.handleAction$handleCallback$invokeCallback$saveState(this.$isNext, this.this$0, this.$callbackIndex);
            this.$parent.setLoading(false);
            MfAlertUtils.INSTANCE.showMessage(this.$parent.getActivity(), sb.toString());
            return;
        }
        WizardManager.handleAction$handleCallback(this.this$0, this.$callbacks, this.$action, this.$parent, this.$wizard, this.$start, this.$breadcrumb, this.$queryParams, this.$additionalParams, this.$step, this.$callback, this.$isNext);
    }

    @Override // com.moneyfarm.data.network.client.MfClientManager.MFCallback
    public void onFailure(MfError error) {
        WizardManager.handleAction$handleCallback$invokeCallback$saveState(this.$isNext, this.this$0, this.$callbackIndex);
        this.$parent.setLoading(false);
        if (error == null || error.getStatusCode() != 400 || !Intrinsics.areEqual("low-financial-experience", error.getError())) {
            WizardManager.INSTANCE.notifyError(this.$parent, error);
            return;
        }
        this.this$0.track(new TrackableEvent.WizardLowFinancialKnowledge(this.$wizard.getKey()));
        WizardManager wizardManager = this.this$0;
        WizardAction basePrimary$default = WizardAction.Companion.basePrimary$default(WizardAction.INSTANCE, null, 1, null);
        final WizardManager wizardManager2 = this.this$0;
        final WizardFlowActivity.WizardFlowFragment wizardFlowFragment = this.$parent;
        final Wizard.Type type = this.$wizard;
        final WizardEntryPoint wizardEntryPoint = this.$start;
        final List<WizardBreadcrumb> list = this.$breadcrumb;
        final WizardStep wizardStep = this.$step;
        final Map<String, String> map = this.$queryParams;
        final Map<String, String> map2 = this.$additionalParams;
        WizardManager.setParams$default(wizardManager, CollectionsKt.listOf(TuplesKt.to(basePrimary$default, new Function1() { // from class: com.moneyfarm.sections.wizard.WizardManager$handleAction$handleCallback$invokeCallback$mfCallback$1$$ExternalSyntheticLambda0
            @Override // kotlin.jvm.functions.Function1
            public final Object invoke(Object obj) {
                Unit onFailure$lambda$1;
                onFailure$lambda$1 = WizardManager$handleAction$handleCallback$invokeCallback$mfCallback$1.onFailure$lambda$1(WizardManager.this, wizardFlowFragment, type, wizardEntryPoint, list, wizardStep, map, map2, (WizardAction) obj);
                return onFailure$lambda$1;
            }
        })), null, null, 6, null);
        this.$parent.clearPages();
        this.$parent.setPage(AbsPage.Page.LowKnowledgeComponentPage);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final Unit onFailure$lambda$1(WizardManager wizardManager, WizardFlowActivity.WizardFlowFragment wizardFlowFragment, Wizard.Type type, WizardEntryPoint wizardEntryPoint, List list, WizardStep wizardStep, Map map, Map map2, WizardAction wizardAction) {
        wizardManager.prevStep(wizardFlowFragment, type, wizardEntryPoint, list, wizardStep, wizardAction, map, map2);
        return Unit.INSTANCE;
    }
}
