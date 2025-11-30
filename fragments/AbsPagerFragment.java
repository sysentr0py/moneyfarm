package com.moneyfarm.fragments;

import android.app.Activity;
import android.content.ComponentCallbacks;
import android.os.Bundle;
import android.view.Menu;
import android.view.View;
import androidx.appcompat.widget.Toolbar;
import androidx.constraintlayout.widget.ConstraintLayout;
import androidx.fragment.app.Fragment;
import androidx.fragment.app.FragmentTransaction;
import com.moneyfarm.R;
import com.moneyfarm.core.facilities.tracking.ITrackableEvent;
import com.moneyfarm.core.facilities.tracking.ITrackableScreen;
import com.moneyfarm.core.facilities.tracking.Trackers;
import com.moneyfarm.core.facilities.tracking.ViewTracking;
import com.moneyfarm.core.utils.CommonUtils;
import com.moneyfarm.i18n.MfS;
import com.moneyfarm.i18n.MfSParam;
import com.moneyfarm.i18n.MfSSmithersKey;
import com.moneyfarm.ui.ButtonSimple;
import com.moneyfarm.ui.HeaderSimple;
import kotlin.Lazy;
import kotlin.LazyKt;
import kotlin.LazyThreadSafetyMode;
import kotlin.Metadata;
import kotlin.Unit;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.Reflection;
import org.koin.android.ext.android.AndroidKoinScopeExtKt;
import org.koin.core.qualifier.Qualifier;

/* compiled from: AbsPagerFragment.kt */
@Metadata(d1 = {"\u0000d\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0005\n\u0002\u0010\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0004\n\u0002\u0010\u000e\n\u0002\b\u0002\n\u0002\u0010\u000b\n\u0002\b\u0004\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0005\n\u0002\u0018\u0002\n\u0002\b\u0003\b'\u0018\u0000 02\u00020\u00012\u00020\u0002:\u0002/0B\u0007¢\u0006\u0004\b\u0003\u0010\u0004J\u0012\u0010\u000b\u001a\u00020\f2\b\u0010\r\u001a\u0004\u0018\u00010\u000eH\u0016J\b\u0010\u000f\u001a\u00020\fH\u0016J\u0010\u0010\u0010\u001a\u00020\f2\u0006\u0010\u0011\u001a\u00020\u0012H\u0004J\b\u0010\u0013\u001a\u00020\fH\u0016J\b\u0010\u0014\u001a\u00020\fH\u0016J\b\u0010\u0015\u001a\u00020\fH\u0016J\n\u0010\u0016\u001a\u0004\u0018\u00010\u0017H\u0016J\n\u0010\u0018\u001a\u0004\u0018\u00010\u0017H\u0016J\b\u0010\u0019\u001a\u00020\u001aH\u0016J\b\u0010\u001b\u001a\u00020\u001aH\u0016J\b\u0010\u001c\u001a\u00020\fH\u0016J\u0010\u0010\u001d\u001a\u00020\f2\u0006\u0010\u001e\u001a\u00020\u001fH\u0016J$\u0010 \u001a\u00020\f2\u0006\u0010!\u001a\u00020\"2\u0012\u0010#\u001a\u000e\u0012\u0004\u0012\u00020\u001a\u0012\u0004\u0012\u00020\f0$H\u0016J\b\u0010%\u001a\u00020\u001aH\u0016J\n\u0010&\u001a\u0004\u0018\u00010\u0017H&J\b\u0010'\u001a\u00020(H&J\n\u0010)\u001a\u0004\u0018\u00010\u0017H\u0014J\n\u0010*\u001a\u0004\u0018\u00010\u0017H\u0014J\n\u0010+\u001a\u0004\u0018\u00010\u0017H\u0014J\u0010\u0010,\u001a\u00020\f2\u0006\u0010-\u001a\u00020.H\u0004R\u001b\u0010\u0005\u001a\u00020\u00068BX\u0082\u0084\u0002¢\u0006\f\n\u0004\b\t\u0010\n\u001a\u0004\b\u0007\u0010\b¨\u00061"}, d2 = {"Lcom/moneyfarm/fragments/AbsPagerFragment;", "Landroidx/fragment/app/Fragment;", "Lcom/moneyfarm/core/facilities/tracking/ITrackableScreen;", "<init>", "()V", "viewTracking", "Lcom/moneyfarm/core/facilities/tracking/ViewTracking;", "getViewTracking", "()Lcom/moneyfarm/core/facilities/tracking/ViewTracking;", "viewTracking$delegate", "Lkotlin/Lazy;", "onCreate", "", "savedInstanceState", "Landroid/os/Bundle;", "onResume", "trackEvent", "event", "Lcom/moneyfarm/core/facilities/tracking/ITrackableEvent;", "onShowMenu", "onContinue", "onPrev", "getBtnContinueLabel", "", "getBtnPrevLabel", "navigationEnabled", "", "showToolbar", "onHide", "onShow", "view", "Landroid/view/View;", "executeFunction", "activity", "Landroid/app/Activity;", "callback", "Lkotlin/Function1;", "canGoBack", "getTitle", "getParent", "Lcom/moneyfarm/fragments/AbsPagerFragment$IPagerFragmentParent;", "getHeaderTitle", "getHeaderSubtitle", "getHeaderCaption", "setupHeader", "header", "Lcom/moneyfarm/ui/HeaderSimple;", "IPagerFragmentParent", "Companion", "app_playStoreRelease"}, k = 1, mv = {2, 2, 0}, xi = ConstraintLayout.LayoutParams.Table.LAYOUT_CONSTRAINT_VERTICAL_CHAINSTYLE)
/* loaded from: classes9.dex */
public abstract class AbsPagerFragment extends Fragment implements ITrackableScreen {

    /* renamed from: viewTracking$delegate, reason: from kotlin metadata */
    private final Lazy viewTracking;

    /* renamed from: Companion, reason: from kotlin metadata */
    public static final Companion INSTANCE = new Companion(null);
    public static final int $stable = 8;

    /* compiled from: AbsPagerFragment.kt */
    @Metadata(d1 = {"\u0000$\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u0002\n\u0002\b\u0002\n\u0002\u0010\b\n\u0000\bf\u0018\u00002\u00020\u0001J\n\u0010\u0002\u001a\u0004\u0018\u00010\u0003H&J\n\u0010\u0004\u001a\u0004\u0018\u00010\u0005H&J\b\u0010\u0006\u001a\u00020\u0007H&J\u0010\u0010\b\u001a\u00020\u00072\u0006\u0010\t\u001a\u00020\nH&¨\u0006\u000bÀ\u0006\u0003"}, d2 = {"Lcom/moneyfarm/fragments/AbsPagerFragment$IPagerFragmentParent;", "", "getBtnContinue", "Lcom/moneyfarm/ui/ButtonSimple;", "getToolbar", "Landroidx/appcompat/widget/Toolbar;", "goNext", "", "goTo", "position", "", "app_playStoreRelease"}, k = 1, mv = {2, 2, 0}, xi = ConstraintLayout.LayoutParams.Table.LAYOUT_CONSTRAINT_VERTICAL_CHAINSTYLE)
    /* loaded from: classes9.dex */
    public interface IPagerFragmentParent {
        ButtonSimple getBtnContinue();

        Toolbar getToolbar();

        void goNext();

        void goTo(int position);
    }

    public boolean canGoBack() {
        return false;
    }

    public String getBtnPrevLabel() {
        return null;
    }

    protected String getHeaderCaption() {
        return null;
    }

    protected String getHeaderSubtitle() {
        return null;
    }

    protected String getHeaderTitle() {
        return null;
    }

    public abstract IPagerFragmentParent getParent();

    public abstract String getTitle();

    public boolean navigationEnabled() {
        return true;
    }

    public void onHide() {
    }

    public void onPrev() {
    }

    public boolean showToolbar() {
        return true;
    }

    /* JADX WARN: Multi-variable type inference failed */
    public AbsPagerFragment() {
        final AbsPagerFragment absPagerFragment = this;
        LazyThreadSafetyMode lazyThreadSafetyMode = LazyThreadSafetyMode.SYNCHRONIZED;
        final Qualifier qualifier = null;
        final Object[] objArr = 0 == true ? 1 : 0;
        this.viewTracking = LazyKt.lazy(lazyThreadSafetyMode, (Function0) new Function0<ViewTracking>() { // from class: com.moneyfarm.fragments.AbsPagerFragment$special$$inlined$inject$default$1
            /* JADX WARN: Type inference failed for: r0v2, types: [com.moneyfarm.core.facilities.tracking.ViewTracking, java.lang.Object] */
            @Override // kotlin.jvm.functions.Function0
            public final ViewTracking invoke() {
                ComponentCallbacks componentCallbacks = absPagerFragment;
                return AndroidKoinScopeExtKt.getKoinScope(componentCallbacks).get(Reflection.getOrCreateKotlinClass(ViewTracking.class), qualifier, objArr);
            }
        });
    }

    private final ViewTracking getViewTracking() {
        return (ViewTracking) this.viewTracking.getValue();
    }

    @Override // androidx.fragment.app.Fragment
    public void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        getViewTracking().registerTracker(this, this);
    }

    /* compiled from: AbsPagerFragment.kt */
    @Metadata(d1 = {"\u0000&\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0003\n\u0002\u0010\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\b\n\u0002\b\u0002\b\u0086\u0003\u0018\u00002\u00020\u0001B\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003J(\u0010\u0004\u001a\u00020\u00052\b\u0010\u0006\u001a\u0004\u0018\u00010\u00072\u0006\u0010\b\u001a\u00020\t2\u0006\u0010\n\u001a\u00020\u000b2\u0006\u0010\f\u001a\u00020\u000b¨\u0006\r"}, d2 = {"Lcom/moneyfarm/fragments/AbsPagerFragment$Companion;", "", "<init>", "()V", "setTransactionAnimation", "", "currentFragment", "Lcom/moneyfarm/fragments/AbsPagerFragment;", "transaction", "Landroidx/fragment/app/FragmentTransaction;", "outPosition", "", "inPosition", "app_playStoreRelease"}, k = 1, mv = {2, 2, 0}, xi = ConstraintLayout.LayoutParams.Table.LAYOUT_CONSTRAINT_VERTICAL_CHAINSTYLE)
    /* loaded from: classes9.dex */
    public static final class Companion {
        public /* synthetic */ Companion(DefaultConstructorMarker defaultConstructorMarker) {
            this();
        }

        private Companion() {
        }

        public final void setTransactionAnimation(AbsPagerFragment currentFragment, FragmentTransaction transaction, int outPosition, int inPosition) {
            Intrinsics.checkNotNullParameter(transaction, "transaction");
            if (currentFragment == null) {
                return;
            }
            if (inPosition > outPosition) {
                transaction.setCustomAnimations(R.anim.enter_right, R.anim.exit_left);
            } else if (inPosition < outPosition) {
                transaction.setCustomAnimations(R.anim.enter_left, R.anim.exit_right);
            } else {
                transaction.setCustomAnimations(R.anim.fade_in, R.anim.exit_top);
            }
        }
    }

    @Override // androidx.fragment.app.Fragment
    public void onResume() {
        super.onResume();
        onShowMenu();
    }

    protected final void trackEvent(ITrackableEvent event) {
        Intrinsics.checkNotNullParameter(event, "event");
        Trackers.INSTANCE.trackEvent(event);
    }

    public void onShowMenu() {
        Menu menu;
        Toolbar toolbar = getParent().getToolbar();
        if (toolbar == null || (menu = toolbar.getMenu()) == null) {
            return;
        }
        menu.clear();
    }

    public void onContinue() {
        getParent().goNext();
    }

    public String getBtnContinueLabel() {
        return MfS.INSTANCE.m12700smithersCeaDx_A(MfSSmithersKey.INSTANCE.m13900getGenericCtaContinueJxLJQgU(), new MfSParam[0]);
    }

    public void onShow(View view) {
        Intrinsics.checkNotNullParameter(view, "view");
        CommonUtils.INSTANCE.closeKeyboard(view);
    }

    public void executeFunction(Activity activity, Function1<? super Boolean, Unit> callback) {
        Intrinsics.checkNotNullParameter(activity, "activity");
        Intrinsics.checkNotNullParameter(callback, "callback");
        callback.invoke(true);
    }

    protected final void setupHeader(HeaderSimple header) {
        Intrinsics.checkNotNullParameter(header, "header");
        HeaderSimple.setTitle$default(header, getHeaderTitle(), 0, 2, null);
        HeaderSimple.setSubtitle$default(header, getHeaderSubtitle(), 0, 2, null);
        HeaderSimple.setCaption$default(header, getHeaderCaption(), 0, 2, null);
    }
}
