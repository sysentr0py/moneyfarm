package com.moneyfarm.sections.wizard.pages;

import android.content.Intent;
import android.view.View;
import android.widget.EditText;
import androidx.activity.result.ActivityResultLauncher;
import androidx.constraintlayout.widget.ConstraintLayout;
import androidx.fragment.app.Fragment;
import androidx.fragment.app.FragmentActivity;
import androidx.fragment.app.FragmentManager;
import androidx.recyclerview.widget.RecyclerView;
import com.google.firebase.remoteconfig.RemoteConfigConstants;
import com.moneyfarm.data.legacy.Wizard;
import com.moneyfarm.data.legacy.WizardEvent;
import com.moneyfarm.domain.entities.error.MfErrorEntity;
import com.moneyfarm.domain.entities.user.UserEntity;
import com.moneyfarm.sections.pension.add.AddPensionActivity;
import com.moneyfarm.sections.wizard.WizardManager;
import com.moneyfarm.sections.wizard.pages.MultiComponentPage;
import io.sentry.protocol.Message;
import java.util.List;
import java.util.Map;
import java.util.Set;
import kotlin.Metadata;
import kotlin.Unit;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.functions.Function4;

/* compiled from: MultiComponentPageDelegate.kt */
@Metadata(d1 = {"\u0000°\u0001\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0010\u000b\n\u0000\n\u0002\u0010\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010%\n\u0002\u0010\u000e\n\u0002\u0010#\n\u0002\u0018\u0002\n\u0002\b\u0005\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\n\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010!\n\u0002\u0018\u0002\n\u0002\b\u0005\n\u0002\u0018\u0002\n\u0002\b\u0005\n\u0002\u0018\u0002\n\u0002\b\u0005\n\u0002\u0010\b\n\u0002\b\u0013\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010$\n\u0000\n\u0002\u0010 \n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\bf\u0018\u00002\u00020\u0001J\b\u0010\u0002\u001a\u00020\u0003H&J\b\u0010\u0004\u001a\u00020\u0005H&J\b\u0010\u0006\u001a\u00020\u0007H&J\u0010\u0010\u001c\u001a\u00020\u00052\u0006\u0010\u001d\u001a\u00020\u0003H&J\b\u0010\u001e\u001a\u00020\u001fH&J\n\u0010 \u001a\u0004\u0018\u00010!H&J\b\u0010\"\u001a\u00020#H&J\n\u0010$\u001a\u0004\u0018\u00010%H&J6\u0010?\u001a\u00020\u00052\u0006\u0010\u0016\u001a\u00020\u00132\u0006\u0010@\u001a\u00020\u00032\b\u0010\u0017\u001a\u0004\u0018\u00010\n2\b\u0010\u0018\u001a\u0004\u0018\u00010\n2\b\u0010\u0019\u001a\u0004\u0018\u00010\nH&Jz\u0010A\u001a\u00020\u00052\b\u0010B\u001a\u0004\u0018\u00010\n2f\u0010C\u001ab\u0012\u0013\u0012\u00110\u0013¢\u0006\f\b\u0014\u0012\b\b\u0015\u0012\u0004\b\b(\u0016\u0012\u0015\u0012\u0013\u0018\u00010\n¢\u0006\f\b\u0014\u0012\b\b\u0015\u0012\u0004\b\b(\u0017\u0012\u0015\u0012\u0013\u0018\u00010\n¢\u0006\f\b\u0014\u0012\b\b\u0015\u0012\u0004\b\b(\u0018\u0012\u0015\u0012\u0013\u0018\u00010\n¢\u0006\f\b\u0014\u0012\b\b\u0015\u0012\u0004\b\b(\u0019\u0012\u0004\u0012\u00020\u00050\u0012H&J\b\u0010D\u001a\u00020\u0005H&J\u0010\u0010E\u001a\u00020\u00052\u0006\u0010F\u001a\u00020\u0003H&J\u001a\u0010G\u001a\u00020\u00052\u0006\u0010H\u001a\u00020\n2\b\u0010\u0019\u001a\u0004\u0018\u00010\u0001H&J\u0012\u0010I\u001a\u0004\u0018\u00010\u00012\u0006\u0010H\u001a\u00020\nH&JZ\u0010J\u001a\u00020\u00052\n\b\u0002\u0010K\u001a\u0004\u0018\u00010\n2\n\b\u0002\u0010L\u001a\u0004\u0018\u00010\n2\n\b\u0002\u0010M\u001a\u0004\u0018\u00010N2\u0018\b\u0002\u0010O\u001a\u0012\u0012\u0004\u0012\u00020\n\u0012\u0006\u0012\u0004\u0018\u00010\u0001\u0018\u00010P2\u0012\b\u0002\u0010Q\u001a\f\u0012\u0006\u0012\u0004\u0018\u00010S\u0018\u00010RH&J\n\u0010T\u001a\u0004\u0018\u00010\nH&J2\u0010U\u001a\u00020\u00052\u0014\u0010V\u001a\u0010\u0012\u0004\u0012\u00020X\u0012\u0004\u0012\u00020\u0005\u0018\u00010W2\u0012\u0010Y\u001a\u000e\u0012\u0004\u0012\u00020Z\u0012\u0004\u0012\u00020\u00050WH&J\u000e\u0010[\u001a\b\u0012\u0004\u0012\u00020]0\\H&J\u000e\u0010^\u001a\b\u0012\u0004\u0012\u00020\n0\\H&R*\u0010\b\u001a\u0014\u0012\u0004\u0012\u00020\n\u0012\n\u0012\b\u0012\u0004\u0012\u00020\f0\u000b0\tX¦\u000e¢\u0006\f\u001a\u0004\b\r\u0010\u000e\"\u0004\b\u000f\u0010\u0010R\u0084\u0001\u0010\u0011\u001an\u0012\u0004\u0012\u00020\n\u0012d\u0012b\u0012\u0013\u0012\u00110\u0013¢\u0006\f\b\u0014\u0012\b\b\u0015\u0012\u0004\b\b(\u0016\u0012\u0015\u0012\u0013\u0018\u00010\n¢\u0006\f\b\u0014\u0012\b\b\u0015\u0012\u0004\b\b(\u0017\u0012\u0015\u0012\u0013\u0018\u00010\n¢\u0006\f\b\u0014\u0012\b\b\u0015\u0012\u0004\b\b(\u0018\u0012\u0015\u0012\u0013\u0018\u00010\n¢\u0006\f\b\u0014\u0012\b\b\u0015\u0012\u0004\b\b(\u0019\u0012\u0004\u0012\u00020\u00050\u00120\tX¦\u000e¢\u0006\f\u001a\u0004\b\u001a\u0010\u000e\"\u0004\b\u001b\u0010\u0010R\u001e\u0010&\u001a\b\u0012\u0004\u0012\u00020(0'X¦\u000e¢\u0006\f\u001a\u0004\b)\u0010*\"\u0004\b+\u0010,R\u0018\u0010-\u001a\u00020.X¦\u000e¢\u0006\f\u001a\u0004\b/\u00100\"\u0004\b1\u00102R \u00103\u001a\n\u0012\u0004\u0012\u00020\u0005\u0018\u000104X¦\u000e¢\u0006\f\u001a\u0004\b5\u00106\"\u0004\b7\u00108R\u0018\u00109\u001a\u00020:X¦\u000e¢\u0006\f\u001a\u0004\b;\u0010<\"\u0004\b=\u0010>¨\u0006_À\u0006\u0003"}, d2 = {"Lcom/moneyfarm/sections/wizard/pages/MultiComponentPageDelegate;", "", "singleComponentMode", "", "checkContinue", "", "getManager", "Lcom/moneyfarm/sections/wizard/WizardManager;", "mDependencyObservers", "", "", "", "Lcom/moneyfarm/sections/wizard/pages/MultiComponentPage$DependencyObserver;", "getMDependencyObservers", "()Ljava/util/Map;", "setMDependencyObservers", "(Ljava/util/Map;)V", "mIdentifierObservers", "Lkotlin/Function4;", "Landroid/widget/EditText;", "Lkotlin/ParameterName;", "name", "callerEditText", RemoteConfigConstants.RequestFieldKey.COUNTRY_CODE, "identifierType", "value", "getMIdentifierObservers", "setMIdentifierObservers", "setLoading", "loading", "getPageFragment", "Landroidx/fragment/app/Fragment;", "getPageFragmentVew", "Landroid/view/View;", "getPageFragmentManager", "Landroidx/fragment/app/FragmentManager;", "getPageActivity", "Landroidx/fragment/app/FragmentActivity;", "mViewHolders", "", "Landroidx/recyclerview/widget/RecyclerView$ViewHolder;", "getMViewHolders", "()Ljava/util/List;", "setMViewHolders", "(Ljava/util/List;)V", "mAdapter", "Lcom/moneyfarm/sections/wizard/pages/MultiComponentPage$MultiComponentAdapter;", "getMAdapter", "()Lcom/moneyfarm/sections/wizard/pages/MultiComponentPage$MultiComponentAdapter;", "setMAdapter", "(Lcom/moneyfarm/sections/wizard/pages/MultiComponentPage$MultiComponentAdapter;)V", "mOnNextCallback", "Lkotlin/Function0;", "getMOnNextCallback", "()Lkotlin/jvm/functions/Function0;", "setMOnNextCallback", "(Lkotlin/jvm/functions/Function0;)V", "mLoadingCounter", "", "getMLoadingCounter", "()I", "setMLoadingCounter", "(I)V", "setIdentifierSync", "temp", "setIdentifierObserver", "componentId", "observer", "onNext", "enableScroll", "enable", "setParam", "key", "getParam", "onLoad", AddPensionActivity.STEP_ID, "url", "paramsStrategy", "Lcom/moneyfarm/data/legacy/Wizard$ParamsStrategy;", Message.JsonKeys.PARAMS, "", "trackEvents", "", "Lcom/moneyfarm/data/legacy/WizardEvent;", "getTitle", "updateMe", "onError", "Lkotlin/Function1;", "Lcom/moneyfarm/domain/entities/error/MfErrorEntity;", "onSuccess", "Lcom/moneyfarm/domain/entities/user/UserEntity;", "getActivityResultLauncher", "Landroidx/activity/result/ActivityResultLauncher;", "Landroid/content/Intent;", "getRequestPermissionLauncher", "app_playStoreRelease"}, k = 1, mv = {2, 2, 0}, xi = ConstraintLayout.LayoutParams.Table.LAYOUT_CONSTRAINT_VERTICAL_CHAINSTYLE)
/* loaded from: classes11.dex */
public interface MultiComponentPageDelegate {
    void checkContinue();

    void enableScroll(boolean enable);

    ActivityResultLauncher<Intent> getActivityResultLauncher();

    MultiComponentPage.MultiComponentAdapter getMAdapter();

    Map<String, Set<MultiComponentPage.DependencyObserver>> getMDependencyObservers();

    Map<String, Function4<EditText, String, String, String, Unit>> getMIdentifierObservers();

    int getMLoadingCounter();

    Function0<Unit> getMOnNextCallback();

    List<RecyclerView.ViewHolder> getMViewHolders();

    WizardManager getManager();

    FragmentActivity getPageActivity();

    Fragment getPageFragment();

    FragmentManager getPageFragmentManager();

    View getPageFragmentVew();

    Object getParam(String key);

    ActivityResultLauncher<String> getRequestPermissionLauncher();

    String getTitle();

    void onLoad(String stepId, String url, Wizard.ParamsStrategy paramsStrategy, Map<String, ? extends Object> params, List<WizardEvent> trackEvents);

    void onNext();

    void setIdentifierObserver(String componentId, Function4<? super EditText, ? super String, ? super String, ? super String, Unit> observer);

    void setIdentifierSync(EditText callerEditText, boolean temp, String countryCode, String identifierType, String value);

    void setLoading(boolean loading);

    void setMAdapter(MultiComponentPage.MultiComponentAdapter multiComponentAdapter);

    void setMDependencyObservers(Map<String, Set<MultiComponentPage.DependencyObserver>> map);

    void setMIdentifierObservers(Map<String, Function4<EditText, String, String, String, Unit>> map);

    void setMLoadingCounter(int i);

    void setMOnNextCallback(Function0<Unit> function0);

    void setMViewHolders(List<RecyclerView.ViewHolder> list);

    void setParam(String key, Object value);

    boolean singleComponentMode();

    void updateMe(Function1<? super MfErrorEntity, Unit> onError, Function1<? super UserEntity, Unit> onSuccess);

    /* compiled from: MultiComponentPageDelegate.kt */
    @Metadata(k = 3, mv = {2, 2, 0}, xi = ConstraintLayout.LayoutParams.Table.LAYOUT_CONSTRAINT_VERTICAL_CHAINSTYLE)
    /* loaded from: classes11.dex */
    public static final class DefaultImpls {
    }

    /* JADX WARN: Multi-variable type inference failed */
    static /* synthetic */ void onLoad$default(MultiComponentPageDelegate multiComponentPageDelegate, String str, String str2, Wizard.ParamsStrategy paramsStrategy, Map map, List list, int i, Object obj) {
        if (obj != null) {
            throw new UnsupportedOperationException("Super calls with default arguments not supported in this target, function: onLoad");
        }
        if ((i & 1) != 0) {
            str = null;
        }
        if ((i & 2) != 0) {
            str2 = null;
        }
        if ((i & 4) != 0) {
            paramsStrategy = null;
        }
        if ((i & 8) != 0) {
            map = null;
        }
        if ((i & 16) != 0) {
            list = null;
        }
        multiComponentPageDelegate.onLoad(str, str2, paramsStrategy, map, list);
    }
}
