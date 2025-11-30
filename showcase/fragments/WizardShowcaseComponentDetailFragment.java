package com.moneyfarm.showcase.fragments;

import android.content.Intent;
import android.os.Build;
import android.os.Bundle;
import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.widget.EditText;
import android.widget.LinearLayout;
import androidx.activity.result.ActivityResult;
import androidx.activity.result.ActivityResultCallback;
import androidx.activity.result.ActivityResultLauncher;
import androidx.activity.result.contract.ActivityResultContracts;
import androidx.constraintlayout.widget.ConstraintLayout;
import androidx.fragment.app.FragmentActivity;
import androidx.fragment.app.FragmentManager;
import androidx.fragment.app.FragmentTransaction;
import androidx.lifecycle.LifecycleOwnerKt;
import androidx.lifecycle.Observer;
import androidx.recyclerview.widget.RecyclerView;
import com.google.firebase.remoteconfig.RemoteConfigConstants;
import com.moneyfarm.MfAbsFragment;
import com.moneyfarm.R;
import com.moneyfarm.core.facilities.tracking.TrackableScreen;
import com.moneyfarm.data.legacy.Wizard;
import com.moneyfarm.data.legacy.WizardAction;
import com.moneyfarm.data.legacy.WizardEvent;
import com.moneyfarm.data.legacy.WizardGroup;
import com.moneyfarm.databinding.ScreenWizardshowcaseBinding;
import com.moneyfarm.sections.pension.add.AddPensionActivity;
import com.moneyfarm.sections.wizard.WizardFlowActivity;
import com.moneyfarm.sections.wizard.WizardManager;
import com.moneyfarm.sections.wizard.components.AbsComponent;
import com.moneyfarm.sections.wizard.pages.AbsPage;
import com.moneyfarm.sections.wizard.pages.MultiComponentPage;
import com.moneyfarm.sections.wizard.pages.MultiComponentPageDelegate;
import com.moneyfarm.sections.wizard.viewmodels.VMComponent;
import com.moneyfarm.sections.wizard.viewmodels.VMGroup;
import com.moneyfarm.showcase.WizardShowcaseViewModel;
import com.salesforce.marketingcloud.UrlHandler;
import io.sentry.protocol.Message;
import io.sentry.rrweb.RRWebVideoEvent;
import java.io.Serializable;
import java.util.ArrayList;
import java.util.LinkedHashMap;
import java.util.List;
import java.util.Map;
import java.util.Set;
import kotlin.Lazy;
import kotlin.LazyKt;
import kotlin.Metadata;
import kotlin.NoWhenBranchMatchedException;
import kotlin.Pair;
import kotlin.Unit;
import kotlin.collections.CollectionsKt;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.functions.Function4;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.Reflection;
import org.koin.android.ext.android.AndroidKoinScopeExtKt;
import org.koin.core.parameter.ParametersHolder;
import org.koin.core.parameter.ParametersHolderKt;

/* compiled from: WizardShowcaseComponentDetailFragment.kt */
@Metadata(d1 = {"\u0000ö\u0001\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0010%\n\u0002\u0010\u000e\n\u0002\u0010\u0000\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000b\n\u0002\b\u0005\n\u0002\u0018\u0002\n\u0002\b\u0004\n\u0002\u0018\u0002\n\u0002\b\u0004\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0004\n\u0002\u0010\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\u0010 \n\u0002\u0018\u0002\n\u0002\b\u0005\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010#\n\u0002\u0018\u0002\n\u0002\b\u0005\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\n\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010!\n\u0002\u0018\u0002\n\u0002\b\u0005\n\u0002\u0018\u0002\n\u0002\b\u0005\n\u0002\u0018\u0002\n\u0002\b\u0005\n\u0002\u0010\b\n\u0002\b\u0013\n\u0002\u0018\u0002\n\u0002\u0010$\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\b\u0007\u0018\u0000 \u0083\u00012\u00020\u00012\u00020\u0002:\u0004\u0083\u0001\u0084\u0001B\u0007¢\u0006\u0004\b\u0003\u0010\u0004J\u000e\u0010 \u001a\b\u0012\u0004\u0012\u00020\u001f0\u001eH\u0016J\u000e\u0010\"\u001a\b\u0012\u0004\u0012\u00020\u00070\u001eH\u0016J\u0012\u0010#\u001a\u00020$2\b\u0010%\u001a\u0004\u0018\u00010&H\u0016J$\u0010'\u001a\u00020(2\u0006\u0010)\u001a\u00020*2\b\u0010+\u001a\u0004\u0018\u00010,2\b\u0010%\u001a\u0004\u0018\u00010&H\u0016J\b\u0010-\u001a\u00020.H\u0016J\b\u00103\u001a\u00020$H\u0002J\u001a\u00104\u001a\u00020$2\u0006\u00105\u001a\u00020(2\b\u0010%\u001a\u0004\u0018\u00010&H\u0016J\b\u0010\u000b\u001a\u00020\fH\u0016J\b\u00106\u001a\u00020$H\u0016J\b\u00107\u001a\u000208H\u0016J\b\u0010K\u001a\u00020\u0000H\u0016J\n\u0010L\u001a\u0004\u0018\u00010(H\u0016J\b\u0010M\u001a\u00020NH\u0016J\n\u0010O\u001a\u0004\u0018\u00010PH\u0016J6\u0010j\u001a\u00020$2\u0006\u0010E\u001a\u00020B2\u0006\u0010k\u001a\u00020\f2\b\u0010F\u001a\u0004\u0018\u00010\u00072\b\u0010G\u001a\u0004\u0018\u00010\u00072\b\u0010H\u001a\u0004\u0018\u00010\u0007H\u0016Jz\u0010l\u001a\u00020$2\b\u0010m\u001a\u0004\u0018\u00010\u00072f\u0010n\u001ab\u0012\u0013\u0012\u00110B¢\u0006\f\bC\u0012\b\bD\u0012\u0004\b\b(E\u0012\u0015\u0012\u0013\u0018\u00010\u0007¢\u0006\f\bC\u0012\b\bD\u0012\u0004\b\b(F\u0012\u0015\u0012\u0013\u0018\u00010\u0007¢\u0006\f\bC\u0012\b\bD\u0012\u0004\b\b(G\u0012\u0015\u0012\u0013\u0018\u00010\u0007¢\u0006\f\bC\u0012\b\bD\u0012\u0004\b\b(H\u0012\u0004\u0012\u00020$0AH\u0016J\b\u0010o\u001a\u00020$H\u0016J\u0010\u0010p\u001a\u00020$2\u0006\u0010q\u001a\u00020\fH\u0016J\u001a\u0010r\u001a\u00020$2\u0006\u0010s\u001a\u00020\u00072\b\u0010H\u001a\u0004\u0018\u00010\bH\u0016J\u0012\u0010t\u001a\u0004\u0018\u00010\b2\u0006\u0010s\u001a\u00020\u0007H\u0016JP\u0010u\u001a\u00020$2\b\u0010v\u001a\u0004\u0018\u00010\u00072\b\u0010w\u001a\u0004\u0018\u00010\u00072\b\u0010x\u001a\u0004\u0018\u00010y2\u0016\u0010\u0005\u001a\u0012\u0012\u0004\u0012\u00020\u0007\u0012\u0006\u0012\u0004\u0018\u00010\b\u0018\u00010z2\u0010\u0010{\u001a\f\u0012\u0006\u0012\u0004\u0018\u00010|\u0018\u000101H\u0016J\n\u0010}\u001a\u0004\u0018\u00010\u0007H\u0016J,\u0010~\u001a\u00020$2\"\u0010\u007f\u001a\u001e\u0012\u0005\u0012\u00030\u0081\u0001\u0012\u0012\u0012\u0010\u0012\u0005\u0012\u00030\u0081\u0001\u0012\u0004\u0012\u00020$0\u0082\u00010\u0080\u0001H\u0002R\u001c\u0010\u0005\u001a\u0010\u0012\u0004\u0012\u00020\u0007\u0012\u0006\u0012\u0004\u0018\u00010\b0\u0006X\u0082\u0004¢\u0006\u0002\n\u0000R\u000e\u0010\t\u001a\u00020\nX\u0082\u0004¢\u0006\u0002\n\u0000R\u001b\u0010\u000b\u001a\u00020\f8BX\u0082\u0084\u0002¢\u0006\f\n\u0004\b\u000f\u0010\u0010\u001a\u0004\b\r\u0010\u000eR\u001d\u0010\u0011\u001a\u0004\u0018\u00010\u00128BX\u0082\u0084\u0002¢\u0006\f\n\u0004\b\u0015\u0010\u0010\u001a\u0004\b\u0013\u0010\u0014R\u001d\u0010\u0016\u001a\u0004\u0018\u00010\u00178BX\u0082\u0084\u0002¢\u0006\f\n\u0004\b\u001a\u0010\u0010\u001a\u0004\b\u0018\u0010\u0019R\u000e\u0010\u001b\u001a\u00020\u001cX\u0082.¢\u0006\u0002\n\u0000R\u0014\u0010\u001d\u001a\b\u0012\u0004\u0012\u00020\u001f0\u001eX\u0082.¢\u0006\u0002\n\u0000R\u0014\u0010!\u001a\b\u0012\u0004\u0012\u00020\u00070\u001eX\u0082.¢\u0006\u0002\n\u0000R\u001a\u0010/\u001a\u000e\u0012\n\u0012\b\u0012\u0004\u0012\u0002020100X\u0082\u0004¢\u0006\u0002\n\u0000R,\u00109\u001a\u0014\u0012\u0004\u0012\u00020\u0007\u0012\n\u0012\b\u0012\u0004\u0012\u00020;0:0\u0006X\u0096\u000e¢\u0006\u000e\n\u0000\u001a\u0004\b<\u0010=\"\u0004\b>\u0010?R\u0086\u0001\u0010@\u001an\u0012\u0004\u0012\u00020\u0007\u0012d\u0012b\u0012\u0013\u0012\u00110B¢\u0006\f\bC\u0012\b\bD\u0012\u0004\b\b(E\u0012\u0015\u0012\u0013\u0018\u00010\u0007¢\u0006\f\bC\u0012\b\bD\u0012\u0004\b\b(F\u0012\u0015\u0012\u0013\u0018\u00010\u0007¢\u0006\f\bC\u0012\b\bD\u0012\u0004\b\b(G\u0012\u0015\u0012\u0013\u0018\u00010\u0007¢\u0006\f\bC\u0012\b\bD\u0012\u0004\b\b(H\u0012\u0004\u0012\u00020$0A0\u0006X\u0096\u000e¢\u0006\u000e\n\u0000\u001a\u0004\bI\u0010=\"\u0004\bJ\u0010?R \u0010Q\u001a\b\u0012\u0004\u0012\u00020S0RX\u0096\u000e¢\u0006\u000e\n\u0000\u001a\u0004\bT\u0010U\"\u0004\bV\u0010WR\u001a\u0010X\u001a\u00020YX\u0096\u000e¢\u0006\u000e\n\u0000\u001a\u0004\bZ\u0010[\"\u0004\b\\\u0010]R\"\u0010^\u001a\n\u0012\u0004\u0012\u00020$\u0018\u00010_X\u0096\u000e¢\u0006\u000e\n\u0000\u001a\u0004\b`\u0010a\"\u0004\bb\u0010cR\u001a\u0010d\u001a\u00020eX\u0096\u000e¢\u0006\u000e\n\u0000\u001a\u0004\bf\u0010g\"\u0004\bh\u0010i¨\u0006\u0085\u0001"}, d2 = {"Lcom/moneyfarm/showcase/fragments/WizardShowcaseComponentDetailFragment;", "Lcom/moneyfarm/MfAbsFragment;", "Lcom/moneyfarm/sections/wizard/pages/MultiComponentPageDelegate;", "<init>", "()V", Message.JsonKeys.PARAMS, "", "", "", "showcaseViewModel", "Lcom/moneyfarm/showcase/WizardShowcaseViewModel;", "singleComponentMode", "", "getSingleComponentMode", "()Z", "singleComponentMode$delegate", "Lkotlin/Lazy;", "group", "Lcom/moneyfarm/data/legacy/WizardGroup;", "getGroup", "()Lcom/moneyfarm/data/legacy/WizardGroup;", "group$delegate", "mode", "Lcom/moneyfarm/showcase/WizardShowcaseViewModel$ShowcaseItemType;", "getMode", "()Lcom/moneyfarm/showcase/WizardShowcaseViewModel$ShowcaseItemType;", "mode$delegate", "binding", "Lcom/moneyfarm/databinding/ScreenWizardshowcaseBinding;", "mResultLauncher", "Landroidx/activity/result/ActivityResultLauncher;", "Landroid/content/Intent;", "getActivityResultLauncher", "mPermissionLauncher", "getRequestPermissionLauncher", "onCreate", "", "savedInstanceState", "Landroid/os/Bundle;", "onCreateView", "Landroid/view/View;", "inflater", "Landroid/view/LayoutInflater;", RRWebVideoEvent.JsonKeys.CONTAINER, "Landroid/view/ViewGroup;", "getTrackableScreen", "Lcom/moneyfarm/core/facilities/tracking/TrackableScreen;", "componentGroupObserver", "Landroidx/lifecycle/Observer;", "", "Lcom/moneyfarm/sections/wizard/viewmodels/VMGroup;", "renderList", "onViewCreated", "view", "checkContinue", "getManager", "Lcom/moneyfarm/sections/wizard/WizardManager;", "mDependencyObservers", "", "Lcom/moneyfarm/sections/wizard/pages/MultiComponentPage$DependencyObserver;", "getMDependencyObservers", "()Ljava/util/Map;", "setMDependencyObservers", "(Ljava/util/Map;)V", "mIdentifierObservers", "Lkotlin/Function4;", "Landroid/widget/EditText;", "Lkotlin/ParameterName;", "name", "callerEditText", RemoteConfigConstants.RequestFieldKey.COUNTRY_CODE, "identifierType", "value", "getMIdentifierObservers", "setMIdentifierObservers", "getPageFragment", "getPageFragmentVew", "getPageFragmentManager", "Landroidx/fragment/app/FragmentManager;", "getPageActivity", "Landroidx/fragment/app/FragmentActivity;", "mViewHolders", "", "Landroidx/recyclerview/widget/RecyclerView$ViewHolder;", "getMViewHolders", "()Ljava/util/List;", "setMViewHolders", "(Ljava/util/List;)V", "mAdapter", "Lcom/moneyfarm/sections/wizard/pages/MultiComponentPage$MultiComponentAdapter;", "getMAdapter", "()Lcom/moneyfarm/sections/wizard/pages/MultiComponentPage$MultiComponentAdapter;", "setMAdapter", "(Lcom/moneyfarm/sections/wizard/pages/MultiComponentPage$MultiComponentAdapter;)V", "mOnNextCallback", "Lkotlin/Function0;", "getMOnNextCallback", "()Lkotlin/jvm/functions/Function0;", "setMOnNextCallback", "(Lkotlin/jvm/functions/Function0;)V", "mLoadingCounter", "", "getMLoadingCounter", "()I", "setMLoadingCounter", "(I)V", "setIdentifierSync", "temp", "setIdentifierObserver", "componentId", "observer", "onNext", "enableScroll", "enable", "setParam", "key", "getParam", "onLoad", AddPensionActivity.STEP_ID, "url", "paramsStrategy", "Lcom/moneyfarm/data/legacy/Wizard$ParamsStrategy;", "", "trackEvents", "Lcom/moneyfarm/data/legacy/WizardEvent;", "getTitle", "onContinue", UrlHandler.ACTION, "Lkotlin/Pair;", "Lcom/moneyfarm/data/legacy/WizardAction;", "Lkotlin/Function1;", "Companion", "ShowcaseLowKnowledgeComponentPageFragment", "app_playStoreRelease"}, k = 1, mv = {2, 2, 0}, xi = ConstraintLayout.LayoutParams.Table.LAYOUT_CONSTRAINT_VERTICAL_CHAINSTYLE)
/* loaded from: classes11.dex */
public final class WizardShowcaseComponentDetailFragment extends MfAbsFragment implements MultiComponentPageDelegate {
    private static final String PREF_MODE = "PREF_MODE";
    private static final String PREF_SINGLE_COMPONENT_MODE = "PREF_SINGLE_COMPONENT_MODE";
    private static final String PREF_TITLE = "PREF_TITLE";
    private static final String PREF_WIZARD_GROUP = "PREF_WIZARD_GROUP";
    private ScreenWizardshowcaseBinding binding;
    private MultiComponentPage.MultiComponentAdapter mAdapter;
    private int mLoadingCounter;
    private Function0<Unit> mOnNextCallback;
    private ActivityResultLauncher<String> mPermissionLauncher;
    private ActivityResultLauncher<Intent> mResultLauncher;

    /* renamed from: Companion, reason: from kotlin metadata */
    public static final Companion INSTANCE = new Companion(null);
    public static final int $stable = 8;
    private final Map<String, Object> params = new LinkedHashMap();
    private final WizardShowcaseViewModel showcaseViewModel = (WizardShowcaseViewModel) AndroidKoinScopeExtKt.getKoinScope(this).get(Reflection.getOrCreateKotlinClass(WizardShowcaseViewModel.class), null, new Function0() { // from class: com.moneyfarm.showcase.fragments.WizardShowcaseComponentDetailFragment$$ExternalSyntheticLambda2
        @Override // kotlin.jvm.functions.Function0
        public final Object invoke() {
            ParametersHolder showcaseViewModel$lambda$0;
            showcaseViewModel$lambda$0 = WizardShowcaseComponentDetailFragment.showcaseViewModel$lambda$0(WizardShowcaseComponentDetailFragment.this);
            return showcaseViewModel$lambda$0;
        }
    });

    /* renamed from: singleComponentMode$delegate, reason: from kotlin metadata */
    private final Lazy singleComponentMode = LazyKt.lazy(new Function0() { // from class: com.moneyfarm.showcase.fragments.WizardShowcaseComponentDetailFragment$$ExternalSyntheticLambda3
        @Override // kotlin.jvm.functions.Function0
        public final Object invoke() {
            boolean singleComponentMode_delegate$lambda$1;
            singleComponentMode_delegate$lambda$1 = WizardShowcaseComponentDetailFragment.singleComponentMode_delegate$lambda$1(WizardShowcaseComponentDetailFragment.this);
            return Boolean.valueOf(singleComponentMode_delegate$lambda$1);
        }
    });

    /* renamed from: group$delegate, reason: from kotlin metadata */
    private final Lazy group = LazyKt.lazy(new Function0() { // from class: com.moneyfarm.showcase.fragments.WizardShowcaseComponentDetailFragment$$ExternalSyntheticLambda4
        @Override // kotlin.jvm.functions.Function0
        public final Object invoke() {
            WizardGroup group_delegate$lambda$2;
            group_delegate$lambda$2 = WizardShowcaseComponentDetailFragment.group_delegate$lambda$2(WizardShowcaseComponentDetailFragment.this);
            return group_delegate$lambda$2;
        }
    });

    /* renamed from: mode$delegate, reason: from kotlin metadata */
    private final Lazy mode = LazyKt.lazy(new Function0() { // from class: com.moneyfarm.showcase.fragments.WizardShowcaseComponentDetailFragment$$ExternalSyntheticLambda5
        @Override // kotlin.jvm.functions.Function0
        public final Object invoke() {
            WizardShowcaseViewModel.ShowcaseItemType mode_delegate$lambda$3;
            mode_delegate$lambda$3 = WizardShowcaseComponentDetailFragment.mode_delegate$lambda$3(WizardShowcaseComponentDetailFragment.this);
            return mode_delegate$lambda$3;
        }
    });
    private final Observer<List<VMGroup>> componentGroupObserver = new Observer() { // from class: com.moneyfarm.showcase.fragments.WizardShowcaseComponentDetailFragment$$ExternalSyntheticLambda6
        @Override // androidx.lifecycle.Observer
        public final void onChanged(Object obj) {
            WizardShowcaseComponentDetailFragment.componentGroupObserver$lambda$8(WizardShowcaseComponentDetailFragment.this, (List) obj);
        }
    };
    private Map<String, Set<MultiComponentPage.DependencyObserver>> mDependencyObservers = new LinkedHashMap();
    private Map<String, Function4<EditText, String, String, String, Unit>> mIdentifierObservers = new LinkedHashMap();
    private List<RecyclerView.ViewHolder> mViewHolders = new ArrayList();

    /* compiled from: WizardShowcaseComponentDetailFragment.kt */
    @Metadata(k = 3, mv = {2, 2, 0}, xi = ConstraintLayout.LayoutParams.Table.LAYOUT_CONSTRAINT_VERTICAL_CHAINSTYLE)
    /* loaded from: classes11.dex */
    public static final /* synthetic */ class WhenMappings {
        public static final /* synthetic */ int[] $EnumSwitchMapping$0;

        static {
            int[] iArr = new int[WizardShowcaseViewModel.ShowcaseItemType.values().length];
            try {
                iArr[WizardShowcaseViewModel.ShowcaseItemType.INJECT_RUNTIME_JSON.ordinal()] = 1;
            } catch (NoSuchFieldError unused) {
            }
            try {
                iArr[WizardShowcaseViewModel.ShowcaseItemType.INJECT_STATIC_JSON.ordinal()] = 2;
            } catch (NoSuchFieldError unused2) {
            }
            $EnumSwitchMapping$0 = iArr;
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    public final void onContinue(Pair<WizardAction, ? extends Function1<? super WizardAction, Unit>> action) {
    }

    @Override // com.moneyfarm.sections.wizard.pages.MultiComponentPageDelegate
    public void checkContinue() {
    }

    @Override // com.moneyfarm.sections.wizard.pages.MultiComponentPageDelegate
    public void enableScroll(boolean enable) {
    }

    @Override // com.moneyfarm.sections.wizard.pages.MultiComponentPageDelegate
    public WizardShowcaseComponentDetailFragment getPageFragment() {
        return this;
    }

    @Override // com.moneyfarm.MfAbsFragment
    public String getTitle() {
        return null;
    }

    @Override // com.moneyfarm.sections.wizard.pages.MultiComponentPageDelegate
    public void onLoad(String stepId, String url, Wizard.ParamsStrategy paramsStrategy, Map<String, ? extends Object> params, List<WizardEvent> trackEvents) {
    }

    @Override // com.moneyfarm.sections.wizard.pages.MultiComponentPageDelegate
    public void onNext() {
    }

    @Override // com.moneyfarm.sections.wizard.pages.MultiComponentPageDelegate
    public void setIdentifierObserver(String componentId, Function4<? super EditText, ? super String, ? super String, ? super String, Unit> observer) {
        Intrinsics.checkNotNullParameter(observer, "observer");
    }

    @Override // com.moneyfarm.sections.wizard.pages.MultiComponentPageDelegate
    public void setIdentifierSync(EditText callerEditText, boolean temp, String countryCode, String identifierType, String value) {
        Intrinsics.checkNotNullParameter(callerEditText, "callerEditText");
    }

    public WizardShowcaseComponentDetailFragment() {
        MultiComponentPage.MultiComponentAdapter multiComponentAdapter = new MultiComponentPage.MultiComponentAdapter(new WizardShowcaseComponentDetailFragment$mAdapter$1(this));
        multiComponentAdapter.setMParent(this);
        this.mAdapter = multiComponentAdapter;
    }

    /* compiled from: WizardShowcaseComponentDetailFragment.kt */
    @Metadata(d1 = {"\u0000@\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0003\n\u0002\u0010\u000e\n\u0002\b\u0004\n\u0002\u0010\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010\u000b\n\u0000\n\u0002\u0018\u0002\n\u0000\b\u0086\u0003\u0018\u00002\u00020\u0001B\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003J\u0018\u0010\t\u001a\u00020\n2\b\u0010\u000b\u001a\u0004\u0018\u00010\f2\u0006\u0010\r\u001a\u00020\u000eJ*\u0010\u000f\u001a\u00020\u00102\u0006\u0010\u0011\u001a\u00020\u00122\u0006\u0010\u0013\u001a\u00020\u00052\u0006\u0010\u0014\u001a\u00020\u00152\b\u0010\u0016\u001a\u0004\u0018\u00010\u0017H\u0002R\u000e\u0010\u0004\u001a\u00020\u0005X\u0082T¢\u0006\u0002\n\u0000R\u000e\u0010\u0006\u001a\u00020\u0005X\u0082T¢\u0006\u0002\n\u0000R\u000e\u0010\u0007\u001a\u00020\u0005X\u0082T¢\u0006\u0002\n\u0000R\u000e\u0010\b\u001a\u00020\u0005X\u0082T¢\u0006\u0002\n\u0000¨\u0006\u0018"}, d2 = {"Lcom/moneyfarm/showcase/fragments/WizardShowcaseComponentDetailFragment$Companion;", "", "<init>", "()V", WizardShowcaseComponentDetailFragment.PREF_MODE, "", WizardShowcaseComponentDetailFragment.PREF_TITLE, WizardShowcaseComponentDetailFragment.PREF_WIZARD_GROUP, WizardShowcaseComponentDetailFragment.PREF_SINGLE_COMPONENT_MODE, "show", "", "activity", "Landroidx/fragment/app/FragmentActivity;", "item", "Lcom/moneyfarm/showcase/WizardShowcaseViewModel$ShowcaseItem;", "getInstance", "Lcom/moneyfarm/showcase/fragments/WizardShowcaseComponentDetailFragment;", "mode", "Lcom/moneyfarm/showcase/WizardShowcaseViewModel$ShowcaseItemType;", "title", "singleComponentMode", "", "group", "Lcom/moneyfarm/data/legacy/WizardGroup;", "app_playStoreRelease"}, k = 1, mv = {2, 2, 0}, xi = ConstraintLayout.LayoutParams.Table.LAYOUT_CONSTRAINT_VERTICAL_CHAINSTYLE)
    /* loaded from: classes11.dex */
    public static final class Companion {
        public /* synthetic */ Companion(DefaultConstructorMarker defaultConstructorMarker) {
            this();
        }

        private Companion() {
        }

        public final void show(FragmentActivity activity, WizardShowcaseViewModel.ShowcaseItem item) {
            FragmentManager supportFragmentManager;
            FragmentTransaction beginTransaction;
            WizardShowcaseComponentDetailFragment companion;
            FragmentTransaction addToBackStack;
            Intrinsics.checkNotNullParameter(item, "item");
            if (activity == null || (supportFragmentManager = activity.getSupportFragmentManager()) == null || (beginTransaction = supportFragmentManager.beginTransaction()) == null) {
                return;
            }
            int i = R.id.mainContent;
            if (Intrinsics.areEqual(item, WizardShowcaseViewModel.INSTANCE.getLowKnowledgeShowcaseItem())) {
                companion = new ShowcaseLowKnowledgeComponentPageFragment();
            } else {
                WizardShowcaseViewModel.ShowcaseItemType type = item.getType();
                String title = item.getTitle();
                Boolean singleComponentMode = item.getSingleComponentMode();
                companion = getInstance(type, title, singleComponentMode != null ? singleComponentMode.booleanValue() : false, item.getGroup());
            }
            FragmentTransaction replace = beginTransaction.replace(i, companion);
            if (replace == null || (addToBackStack = replace.addToBackStack("showcaseComponentDetail")) == null) {
                return;
            }
            addToBackStack.commit();
        }

        private final WizardShowcaseComponentDetailFragment getInstance(WizardShowcaseViewModel.ShowcaseItemType mode, String title, boolean singleComponentMode, WizardGroup group) {
            WizardShowcaseComponentDetailFragment wizardShowcaseComponentDetailFragment = new WizardShowcaseComponentDetailFragment();
            Bundle bundle = new Bundle();
            bundle.putSerializable(WizardShowcaseComponentDetailFragment.PREF_MODE, mode);
            bundle.putString(WizardShowcaseComponentDetailFragment.PREF_TITLE, title);
            bundle.putSerializable(WizardShowcaseComponentDetailFragment.PREF_WIZARD_GROUP, group);
            bundle.putBoolean(WizardShowcaseComponentDetailFragment.PREF_SINGLE_COMPONENT_MODE, singleComponentMode);
            wizardShowcaseComponentDetailFragment.setArguments(bundle);
            return wizardShowcaseComponentDetailFragment;
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final ParametersHolder showcaseViewModel$lambda$0(WizardShowcaseComponentDetailFragment wizardShowcaseComponentDetailFragment) {
        return ParametersHolderKt.parametersOf(LifecycleOwnerKt.getLifecycleScope(wizardShowcaseComponentDetailFragment));
    }

    private final boolean getSingleComponentMode() {
        return ((Boolean) this.singleComponentMode.getValue()).booleanValue();
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final boolean singleComponentMode_delegate$lambda$1(WizardShowcaseComponentDetailFragment wizardShowcaseComponentDetailFragment) {
        Bundle arguments = wizardShowcaseComponentDetailFragment.getArguments();
        if (arguments != null) {
            return arguments.getBoolean(PREF_SINGLE_COMPONENT_MODE, false);
        }
        return false;
    }

    private final WizardGroup getGroup() {
        return (WizardGroup) this.group.getValue();
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final WizardGroup group_delegate$lambda$2(WizardShowcaseComponentDetailFragment wizardShowcaseComponentDetailFragment) {
        WizardGroup wizardGroup;
        Object obj;
        Bundle arguments = wizardShowcaseComponentDetailFragment.getArguments();
        if (arguments != null) {
            if (Build.VERSION.SDK_INT >= 33) {
                obj = arguments.getSerializable(PREF_WIZARD_GROUP, WizardGroup.class);
            } else {
                Object serializable = arguments.getSerializable(PREF_WIZARD_GROUP);
                if (!(serializable instanceof WizardGroup)) {
                    serializable = null;
                }
                obj = (Serializable) ((WizardGroup) serializable);
            }
            wizardGroup = (WizardGroup) obj;
        } else {
            wizardGroup = null;
        }
        if (wizardGroup instanceof WizardGroup) {
            return wizardGroup;
        }
        return null;
    }

    private final WizardShowcaseViewModel.ShowcaseItemType getMode() {
        return (WizardShowcaseViewModel.ShowcaseItemType) this.mode.getValue();
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final WizardShowcaseViewModel.ShowcaseItemType mode_delegate$lambda$3(WizardShowcaseComponentDetailFragment wizardShowcaseComponentDetailFragment) {
        WizardShowcaseViewModel.ShowcaseItemType showcaseItemType;
        Object obj;
        Bundle arguments = wizardShowcaseComponentDetailFragment.getArguments();
        if (arguments != null) {
            if (Build.VERSION.SDK_INT >= 33) {
                obj = arguments.getSerializable(PREF_MODE, WizardShowcaseViewModel.ShowcaseItemType.class);
            } else {
                Object serializable = arguments.getSerializable(PREF_MODE);
                if (!(serializable instanceof WizardShowcaseViewModel.ShowcaseItemType)) {
                    serializable = null;
                }
                obj = (Serializable) ((WizardShowcaseViewModel.ShowcaseItemType) serializable);
            }
            showcaseItemType = (WizardShowcaseViewModel.ShowcaseItemType) obj;
        } else {
            showcaseItemType = null;
        }
        if (showcaseItemType instanceof WizardShowcaseViewModel.ShowcaseItemType) {
            return showcaseItemType;
        }
        return null;
    }

    @Override // com.moneyfarm.sections.wizard.pages.MultiComponentPageDelegate
    public ActivityResultLauncher<Intent> getActivityResultLauncher() {
        ActivityResultLauncher<Intent> activityResultLauncher = this.mResultLauncher;
        if (activityResultLauncher != null) {
            return activityResultLauncher;
        }
        Intrinsics.throwUninitializedPropertyAccessException("mResultLauncher");
        return null;
    }

    @Override // com.moneyfarm.sections.wizard.pages.MultiComponentPageDelegate
    public ActivityResultLauncher<String> getRequestPermissionLauncher() {
        ActivityResultLauncher<String> activityResultLauncher = this.mPermissionLauncher;
        if (activityResultLauncher != null) {
            return activityResultLauncher;
        }
        Intrinsics.throwUninitializedPropertyAccessException("mPermissionLauncher");
        return null;
    }

    @Override // com.moneyfarm.MfAbsFragment, androidx.fragment.app.Fragment
    public void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        ActivityResultLauncher<Intent> registerForActivityResult = registerForActivityResult(new ActivityResultContracts.StartActivityForResult(), new ActivityResultCallback() { // from class: com.moneyfarm.showcase.fragments.WizardShowcaseComponentDetailFragment$$ExternalSyntheticLambda0
            @Override // androidx.activity.result.ActivityResultCallback
            public final void onActivityResult(Object obj) {
                WizardShowcaseComponentDetailFragment.onCreate$lambda$5(WizardShowcaseComponentDetailFragment.this, (ActivityResult) obj);
            }
        });
        Intrinsics.checkNotNullExpressionValue(registerForActivityResult, "registerForActivityResult(...)");
        this.mResultLauncher = registerForActivityResult;
        ActivityResultLauncher<String> registerForActivityResult2 = registerForActivityResult(new ActivityResultContracts.RequestPermission(), new ActivityResultCallback() { // from class: com.moneyfarm.showcase.fragments.WizardShowcaseComponentDetailFragment$$ExternalSyntheticLambda1
            @Override // androidx.activity.result.ActivityResultCallback
            public final void onActivityResult(Object obj) {
                WizardShowcaseComponentDetailFragment.onCreate$lambda$7(WizardShowcaseComponentDetailFragment.this, (Boolean) obj);
            }
        });
        Intrinsics.checkNotNullExpressionValue(registerForActivityResult2, "registerForActivityResult(...)");
        this.mPermissionLauncher = registerForActivityResult2;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final void onCreate$lambda$5(WizardShowcaseComponentDetailFragment wizardShowcaseComponentDetailFragment, ActivityResult result) {
        Intrinsics.checkNotNullParameter(result, "result");
        for (RecyclerView.ViewHolder viewHolder : wizardShowcaseComponentDetailFragment.getMViewHolders()) {
            AbsComponent absComponent = viewHolder instanceof AbsComponent ? (AbsComponent) viewHolder : null;
            if (absComponent != null) {
                absComponent.onActivityResult(result.getResultCode(), result.getData());
            }
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final void onCreate$lambda$7(WizardShowcaseComponentDetailFragment wizardShowcaseComponentDetailFragment, Boolean isGranted) {
        Intrinsics.checkNotNullParameter(isGranted, "isGranted");
        for (RecyclerView.ViewHolder viewHolder : wizardShowcaseComponentDetailFragment.getMViewHolders()) {
            AbsComponent absComponent = viewHolder instanceof AbsComponent ? (AbsComponent) viewHolder : null;
            if (absComponent != null) {
                absComponent.onRequestPermissionResult(isGranted.booleanValue());
            }
        }
    }

    @Override // androidx.fragment.app.Fragment
    public View onCreateView(LayoutInflater inflater, ViewGroup container, Bundle savedInstanceState) {
        Intrinsics.checkNotNullParameter(inflater, "inflater");
        ScreenWizardshowcaseBinding inflate = ScreenWizardshowcaseBinding.inflate(inflater, container, false);
        Intrinsics.checkNotNullExpressionValue(inflate, "inflate(...)");
        this.binding = inflate;
        ScreenWizardshowcaseBinding screenWizardshowcaseBinding = null;
        if (inflate == null) {
            Intrinsics.throwUninitializedPropertyAccessException("binding");
            inflate = null;
        }
        LinearLayout root = inflate.getRoot();
        Intrinsics.checkNotNullExpressionValue(root, "getRoot(...)");
        onInflateView(root);
        WizardShowcaseComponentDetailFragment wizardShowcaseComponentDetailFragment = this;
        Bundle arguments = getArguments();
        MfAbsFragment.setupToolbar$default(wizardShowcaseComponentDetailFragment, arguments != null ? arguments.getString(PREF_TITLE) : null, false, 2, null);
        ScreenWizardshowcaseBinding screenWizardshowcaseBinding2 = this.binding;
        if (screenWizardshowcaseBinding2 == null) {
            Intrinsics.throwUninitializedPropertyAccessException("binding");
        } else {
            screenWizardshowcaseBinding = screenWizardshowcaseBinding2;
        }
        LinearLayout root2 = screenWizardshowcaseBinding.getRoot();
        Intrinsics.checkNotNullExpressionValue(root2, "getRoot(...)");
        return root2;
    }

    @Override // com.moneyfarm.core.facilities.tracking.ITrackableScreen
    public TrackableScreen getTrackableScreen() {
        return TrackableScreen.UnknownScreen;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final void componentGroupObserver$lambda$8(WizardShowcaseComponentDetailFragment wizardShowcaseComponentDetailFragment, List groups) {
        List<VMComponent> emptyList;
        Intrinsics.checkNotNullParameter(groups, "groups");
        wizardShowcaseComponentDetailFragment.getMAdapter().getMComponents().clear();
        List<VMComponent> mComponents = wizardShowcaseComponentDetailFragment.getMAdapter().getMComponents();
        VMGroup vMGroup = (VMGroup) CollectionsKt.firstOrNull(groups);
        if (vMGroup == null || (emptyList = vMGroup.getComponents()) == null) {
            emptyList = CollectionsKt.emptyList();
        }
        mComponents.addAll(emptyList);
        wizardShowcaseComponentDetailFragment.renderList();
    }

    private final void renderList() {
        ScreenWizardshowcaseBinding screenWizardshowcaseBinding = this.binding;
        if (screenWizardshowcaseBinding == null) {
            Intrinsics.throwUninitializedPropertyAccessException("binding");
            screenWizardshowcaseBinding = null;
        }
        ViewGroup viewGroup = (ViewGroup) screenWizardshowcaseBinding.getRoot().findViewById(R.id.contentWrapper);
        if (viewGroup != null) {
            viewGroup.removeAllViews();
            getMViewHolders().clear();
            int globalSize = getMAdapter().getGlobalSize();
            for (int i = 0; i < globalSize; i++) {
                RecyclerView.ViewHolder onCreateViewHolder = getMAdapter().onCreateViewHolder(viewGroup, getMAdapter().getItemViewType(i));
                getMViewHolders().add(onCreateViewHolder);
                getMAdapter().onBindViewHolder(onCreateViewHolder, i);
                viewGroup.addView(onCreateViewHolder.itemView);
            }
        }
    }

    @Override // androidx.fragment.app.Fragment
    public void onViewCreated(View view, Bundle savedInstanceState) {
        Intrinsics.checkNotNullParameter(view, "view");
        super.onViewCreated(view, savedInstanceState);
        this.showcaseViewModel.getSupportedComponentGroupLiveData().observe(getViewLifecycleOwner(), this.componentGroupObserver);
        WizardShowcaseViewModel.ShowcaseItemType mode = getMode();
        int i = mode == null ? -1 : WhenMappings.$EnumSwitchMapping$0[mode.ordinal()];
        if (i != -1) {
            if (i == 1) {
                this.showcaseViewModel.attachFirebaseListener();
            } else {
                if (i != 2) {
                    throw new NoWhenBranchMatchedException();
                }
                this.showcaseViewModel.initializeGroup(getGroup());
            }
        }
    }

    @Override // com.moneyfarm.sections.wizard.pages.MultiComponentPageDelegate
    public boolean singleComponentMode() {
        return getMode() == WizardShowcaseViewModel.ShowcaseItemType.INJECT_STATIC_JSON ? getSingleComponentMode() : getMAdapter().getGlobalSize() == 1;
    }

    @Override // com.moneyfarm.sections.wizard.pages.MultiComponentPageDelegate
    public WizardManager getManager() {
        return this.showcaseViewModel.getWizardManager();
    }

    @Override // com.moneyfarm.sections.wizard.pages.MultiComponentPageDelegate
    public Map<String, Set<MultiComponentPage.DependencyObserver>> getMDependencyObservers() {
        return this.mDependencyObservers;
    }

    @Override // com.moneyfarm.sections.wizard.pages.MultiComponentPageDelegate
    public void setMDependencyObservers(Map<String, Set<MultiComponentPage.DependencyObserver>> map) {
        Intrinsics.checkNotNullParameter(map, "<set-?>");
        this.mDependencyObservers = map;
    }

    @Override // com.moneyfarm.sections.wizard.pages.MultiComponentPageDelegate
    public Map<String, Function4<EditText, String, String, String, Unit>> getMIdentifierObservers() {
        return this.mIdentifierObservers;
    }

    @Override // com.moneyfarm.sections.wizard.pages.MultiComponentPageDelegate
    public void setMIdentifierObservers(Map<String, Function4<EditText, String, String, String, Unit>> map) {
        Intrinsics.checkNotNullParameter(map, "<set-?>");
        this.mIdentifierObservers = map;
    }

    @Override // com.moneyfarm.sections.wizard.pages.MultiComponentPageDelegate
    public View getPageFragmentVew() {
        return getView();
    }

    @Override // com.moneyfarm.sections.wizard.pages.MultiComponentPageDelegate
    public FragmentManager getPageFragmentManager() {
        FragmentManager childFragmentManager = getChildFragmentManager();
        Intrinsics.checkNotNullExpressionValue(childFragmentManager, "getChildFragmentManager(...)");
        return childFragmentManager;
    }

    @Override // com.moneyfarm.sections.wizard.pages.MultiComponentPageDelegate
    public FragmentActivity getPageActivity() {
        return getActivity();
    }

    @Override // com.moneyfarm.sections.wizard.pages.MultiComponentPageDelegate
    public List<RecyclerView.ViewHolder> getMViewHolders() {
        return this.mViewHolders;
    }

    @Override // com.moneyfarm.sections.wizard.pages.MultiComponentPageDelegate
    public void setMViewHolders(List<RecyclerView.ViewHolder> list) {
        Intrinsics.checkNotNullParameter(list, "<set-?>");
        this.mViewHolders = list;
    }

    @Override // com.moneyfarm.sections.wizard.pages.MultiComponentPageDelegate
    public MultiComponentPage.MultiComponentAdapter getMAdapter() {
        return this.mAdapter;
    }

    @Override // com.moneyfarm.sections.wizard.pages.MultiComponentPageDelegate
    public void setMAdapter(MultiComponentPage.MultiComponentAdapter multiComponentAdapter) {
        Intrinsics.checkNotNullParameter(multiComponentAdapter, "<set-?>");
        this.mAdapter = multiComponentAdapter;
    }

    @Override // com.moneyfarm.sections.wizard.pages.MultiComponentPageDelegate
    public Function0<Unit> getMOnNextCallback() {
        return this.mOnNextCallback;
    }

    @Override // com.moneyfarm.sections.wizard.pages.MultiComponentPageDelegate
    public void setMOnNextCallback(Function0<Unit> function0) {
        this.mOnNextCallback = function0;
    }

    @Override // com.moneyfarm.sections.wizard.pages.MultiComponentPageDelegate
    public int getMLoadingCounter() {
        return this.mLoadingCounter;
    }

    @Override // com.moneyfarm.sections.wizard.pages.MultiComponentPageDelegate
    public void setMLoadingCounter(int i) {
        this.mLoadingCounter = i;
    }

    @Override // com.moneyfarm.sections.wizard.pages.MultiComponentPageDelegate
    public void setParam(String key, Object value) {
        Intrinsics.checkNotNullParameter(key, "key");
        this.params.put(key, value);
    }

    @Override // com.moneyfarm.sections.wizard.pages.MultiComponentPageDelegate
    public Object getParam(String key) {
        Intrinsics.checkNotNullParameter(key, "key");
        return this.params.get(key);
    }

    /* compiled from: WizardShowcaseComponentDetailFragment.kt */
    @Metadata(d1 = {"\u0000\u0012\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0010\u0002\n\u0000\b\u0007\u0018\u00002\u00020\u0001B\u0007¢\u0006\u0004\b\u0002\u0010\u0003J\b\u0010\u0004\u001a\u00020\u0005H\u0016¨\u0006\u0006"}, d2 = {"Lcom/moneyfarm/showcase/fragments/WizardShowcaseComponentDetailFragment$ShowcaseLowKnowledgeComponentPageFragment;", "Lcom/moneyfarm/sections/wizard/WizardFlowActivity$WizardFlowFragment;", "<init>", "()V", "setupPages", "", "app_playStoreRelease"}, k = 1, mv = {2, 2, 0}, xi = ConstraintLayout.LayoutParams.Table.LAYOUT_CONSTRAINT_VERTICAL_CHAINSTYLE)
    /* loaded from: classes11.dex */
    public static final class ShowcaseLowKnowledgeComponentPageFragment extends WizardFlowActivity.WizardFlowFragment {
        public static final int $stable = 8;

        /* JADX WARN: Multi-variable type inference failed */
        public ShowcaseLowKnowledgeComponentPageFragment() {
            Bundle bundle = new Bundle();
            bundle.putString(WizardFlowActivity.PARAM_WIZARD, Wizard.Type.OnBoarding.getKey());
            bundle.putSerializable(WizardFlowActivity.PARAM_QUERY_PARAMS, (Serializable) new Pair[0]);
            setArguments(bundle);
        }

        @Override // com.moneyfarm.sections.wizard.WizardFlowActivity.WizardFlowFragment, com.moneyfarm.fragments.AbsPagerWrapperFragment
        public void setupPages() {
            getPages().clear();
            getPages().add(AbsPage.Page.LowKnowledgeComponentPage);
        }
    }
}
