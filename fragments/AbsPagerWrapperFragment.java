package com.moneyfarm.fragments;

import android.os.Bundle;
import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import androidx.constraintlayout.widget.ConstraintLayout;
import androidx.fragment.app.FragmentActivity;
import androidx.fragment.app.FragmentTransaction;
import com.moneyfarm.MfAbsFragment;
import com.moneyfarm.R;
import com.moneyfarm.core.facilities.tracking.TrackableEvent;
import com.moneyfarm.core.facilities.tracking.Trackers;
import com.moneyfarm.fragments.AbsPagerFragment;
import com.moneyfarm.ui.ButtonSimple;
import com.rudderstack.android.sdk.core.MessageType;
import io.sentry.protocol.Message;
import io.sentry.rrweb.RRWebVideoEvent;
import java.util.ArrayList;
import java.util.Iterator;
import java.util.LinkedHashMap;
import java.util.List;
import java.util.ListIterator;
import java.util.Map;
import kotlin.Metadata;
import kotlin.jvm.internal.Intrinsics;

/* compiled from: AbsPagerWrapperFragment.kt */
@Metadata(d1 = {"\u0000l\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0010\u0002\n\u0002\b\u0002\n\u0002\u0010%\n\u0002\u0010\u000e\n\u0002\u0010\u0000\n\u0002\b\u0003\n\u0002\u0010!\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0010\u000b\n\u0002\b\u0005\n\u0002\u0010\b\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0004\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u001f\b'\u0018\u00002\u00020\u00012\u00020\u0002B\u0007¢\u0006\u0004\b\u0003\u0010\u0004J\b\u0010\u0005\u001a\u00020\u0006H&J\b\u0010\u0007\u001a\u00020\u0006H&J\u0012\u0010\u001d\u001a\u0004\u0018\u00010\u001e2\b\u0010\u001f\u001a\u0004\u0018\u00010 J\n\u0010\u001d\u001a\u0004\u0018\u00010\u001eH\u0016J\u0014\u0010!\u001a\u0004\u0018\u00010\u001e2\b\u0010\u001f\u001a\u0004\u0018\u00010 H\u0002J\n\u0010!\u001a\u0004\u0018\u00010\u001eH\u0002J\u0014\u0010\"\u001a\u0004\u0018\u00010 2\b\u0010\u001f\u001a\u0004\u0018\u00010 H\u0002J\n\u0010\"\u001a\u0004\u0018\u00010 H\u0014J\u0012\u0010#\u001a\u00020\u00062\b\u0010$\u001a\u0004\u0018\u00010%H\u0016J&\u0010&\u001a\u0004\u0018\u00010 2\u0006\u0010'\u001a\u00020(2\b\u0010)\u001a\u0004\u0018\u00010*2\b\u0010$\u001a\u0004\u0018\u00010%H\u0016J\u001a\u0010+\u001a\u00020\u00062\u0006\u0010\u001f\u001a\u00020 2\b\u0010$\u001a\u0004\u0018\u00010%H\u0016J\b\u0010,\u001a\u00020\u0006H\u0016J\u0006\u0010-\u001a\u00020\u0006J\b\u0010.\u001a\u00020\u0006H\u0002J\b\u0010/\u001a\u0004\u0018\u00010\u0010J\b\u00100\u001a\u0004\u0018\u00010\u0010J\u0012\u00101\u001a\u0004\u0018\u00010\u00102\u0006\u00102\u001a\u00020\u001aH\u0002J\u0018\u00103\u001a\u00020\u00062\u0006\u00104\u001a\u00020\u00102\b\b\u0002\u00105\u001a\u00020\u0014J\u0016\u00106\u001a\u00020\u00062\u0006\u00107\u001a\u00020\u00102\u0006\u00108\u001a\u00020\u001aJ\u0006\u00109\u001a\u00020\u0006J\b\u0010:\u001a\u00020\u0006H\u0016J\b\u0010;\u001a\u00020\u0006H\u0016J\u0010\u0010<\u001a\u00020\u00062\u0006\u00102\u001a\u00020\u001aH\u0016J\u0018\u0010=\u001a\u00020\u00062\u0006\u0010>\u001a\u00020\u001a2\u0006\u0010?\u001a\u00020\u001aH\u0016J\b\u0010@\u001a\u00020\u0014H\u0016J\u0012\u0010A\u001a\u00020\u00142\b\b\u0002\u0010B\u001a\u00020\u001aH\u0016J\u0010\u0010C\u001a\u00020\u00062\u0006\u0010B\u001a\u00020\u001aH\u0002J\n\u0010D\u001a\u0004\u0018\u00010*H\u0004J\b\u0010E\u001a\u00020\u0006H\u0004J\b\u0010F\u001a\u00020\u001aH\u0002J\u0010\u0010G\u001a\u00020\u00142\u0006\u00102\u001a\u00020\u001aH\u0002J\u0010\u0010H\u001a\u00020\u00142\u0006\u00102\u001a\u00020\u001aH\u0002R\u001f\u0010\b\u001a\u0010\u0012\u0004\u0012\u00020\n\u0012\u0006\u0012\u0004\u0018\u00010\u000b0\t¢\u0006\b\n\u0000\u001a\u0004\b\f\u0010\rR\u0017\u0010\u000e\u001a\b\u0012\u0004\u0012\u00020\u00100\u000f¢\u0006\b\n\u0000\u001a\u0004\b\u0011\u0010\u0012R\u001a\u0010\u0013\u001a\u00020\u0014X\u0084\u000e¢\u0006\u000e\n\u0000\u001a\u0004\b\u0015\u0010\u0016\"\u0004\b\u0017\u0010\u0018R\u000e\u0010\u0019\u001a\u00020\u001aX\u0082\u000e¢\u0006\u0002\n\u0000R\u0010\u0010\u001b\u001a\u0004\u0018\u00010\u001cX\u0082\u000e¢\u0006\u0002\n\u0000¨\u0006I"}, d2 = {"Lcom/moneyfarm/fragments/AbsPagerWrapperFragment;", "Lcom/moneyfarm/MfAbsFragment;", "Lcom/moneyfarm/fragments/AbsPagerFragment$IPagerFragmentParent;", "<init>", "()V", "onFinished", "", "setupPages", Message.JsonKeys.PARAMS, "", "", "", "getParams", "()Ljava/util/Map;", "pages", "", "Lcom/moneyfarm/fragments/AbsPage;", "getPages", "()Ljava/util/List;", "skipOnResume", "", "getSkipOnResume", "()Z", "setSkipOnResume", "(Z)V", "currentItem", "", "currentFragment", "Lcom/moneyfarm/fragments/AbsPagerFragment;", "getBtnContinue", "Lcom/moneyfarm/ui/ButtonSimple;", "view", "Landroid/view/View;", "getBtnPrev", "getBtnsContainer", "onCreate", "savedInstanceState", "Landroid/os/Bundle;", "onCreateView", "inflater", "Landroid/view/LayoutInflater;", RRWebVideoEvent.JsonKeys.CONTAINER, "Landroid/view/ViewGroup;", "onViewCreated", "onResume", "onContinue", "onPrev", "getCurrentPage", "getPreviousPage", "getPageAt", "position", "replaceCurrentPage", "replaceWith", "clearPreviousPages", "addPageAt", MessageType.PAGE, "index", "restart", "clearPages", "goNext", "goTo", "onPageChanged", "previousPosition", "currentPosition", "canGoBack", "showClose", "item", "setPage", "getProgressContainer", "refreshCurrentUINode", "prevUINode", "hasUINodesBefore", "skipAllUINodesBefore", "app_playStoreRelease"}, k = 1, mv = {2, 2, 0}, xi = ConstraintLayout.LayoutParams.Table.LAYOUT_CONSTRAINT_VERTICAL_CHAINSTYLE)
/* loaded from: classes9.dex */
public abstract class AbsPagerWrapperFragment extends MfAbsFragment implements AbsPagerFragment.IPagerFragmentParent {
    public static final int $stable = 8;
    private AbsPagerFragment currentFragment;
    private boolean skipOnResume;
    private final Map<String, Object> params = new LinkedHashMap();
    private final List<AbsPage> pages = new ArrayList();
    private int currentItem = -1;

    public abstract void onFinished();

    public void onPageChanged(int previousPosition, int currentPosition) {
    }

    public abstract void setupPages();

    public final Map<String, Object> getParams() {
        return this.params;
    }

    public final List<AbsPage> getPages() {
        return this.pages;
    }

    protected final boolean getSkipOnResume() {
        return this.skipOnResume;
    }

    protected final void setSkipOnResume(boolean z) {
        this.skipOnResume = z;
    }

    public final ButtonSimple getBtnContinue(View view) {
        if (view != null) {
            return (ButtonSimple) view.findViewById(R.id.btnContinue);
        }
        return null;
    }

    @Override // com.moneyfarm.fragments.AbsPagerFragment.IPagerFragmentParent
    public ButtonSimple getBtnContinue() {
        return getBtnContinue(getView());
    }

    private final ButtonSimple getBtnPrev(View view) {
        if (view != null) {
            return (ButtonSimple) view.findViewById(R.id.btnPrev);
        }
        return null;
    }

    private final ButtonSimple getBtnPrev() {
        return getBtnPrev(getView());
    }

    private final View getBtnsContainer(View view) {
        if (view != null) {
            return view.findViewById(R.id.btnsContainer);
        }
        return null;
    }

    /* JADX INFO: Access modifiers changed from: protected */
    public View getBtnsContainer() {
        return getBtnsContainer(getView());
    }

    @Override // com.moneyfarm.MfAbsFragment, androidx.fragment.app.Fragment
    public void onCreate(Bundle savedInstanceState) {
        setupPages();
        super.onCreate(savedInstanceState);
    }

    @Override // androidx.fragment.app.Fragment
    public View onCreateView(LayoutInflater inflater, ViewGroup container, Bundle savedInstanceState) {
        Intrinsics.checkNotNullParameter(inflater, "inflater");
        View inflate = inflater.inflate(R.layout.screen_pager_wrapper_fragment, container, false);
        Intrinsics.checkNotNullExpressionValue(inflate, "inflate(...)");
        return onInflateView(inflate);
    }

    @Override // androidx.fragment.app.Fragment
    public void onViewCreated(View view, Bundle savedInstanceState) {
        Intrinsics.checkNotNullParameter(view, "view");
        super.onViewCreated(view, savedInstanceState);
        setLoading(false);
        ButtonSimple btnContinue = getBtnContinue(view);
        if (btnContinue != null) {
            btnContinue.setVisibility(8);
        }
        ButtonSimple btnContinue2 = getBtnContinue(view);
        if (btnContinue2 != null) {
            btnContinue2.setOnClickListener(new View.OnClickListener() { // from class: com.moneyfarm.fragments.AbsPagerWrapperFragment$$ExternalSyntheticLambda0
                @Override // android.view.View.OnClickListener
                public final void onClick(View view2) {
                    AbsPagerWrapperFragment.this.onContinue();
                }
            });
        }
        ButtonSimple btnPrev = getBtnPrev(view);
        if (btnPrev != null) {
            btnPrev.setVisibility(8);
        }
        ButtonSimple btnPrev2 = getBtnPrev(view);
        if (btnPrev2 != null) {
            btnPrev2.setStyle(ButtonSimple.Style.Secondary.INSTANCE);
        }
        ButtonSimple btnPrev3 = getBtnPrev(view);
        if (btnPrev3 != null) {
            btnPrev3.setOnClickListener(new View.OnClickListener() { // from class: com.moneyfarm.fragments.AbsPagerWrapperFragment$$ExternalSyntheticLambda1
                @Override // android.view.View.OnClickListener
                public final void onClick(View view2) {
                    AbsPagerWrapperFragment.this.onPrev();
                }
            });
        }
    }

    @Override // com.moneyfarm.MfAbsFragment, androidx.fragment.app.Fragment
    public void onResume() {
        super.onResume();
        if (this.skipOnResume) {
            this.skipOnResume = false;
            return;
        }
        int i = this.currentItem;
        if (i < 0) {
            goNext();
        } else {
            setPage(i);
        }
    }

    public final void onContinue() {
        AbsPagerFragment absPagerFragment = this.currentFragment;
        if (absPagerFragment != null) {
            absPagerFragment.onContinue();
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    public final void onPrev() {
        AbsPagerFragment absPagerFragment = this.currentFragment;
        if (absPagerFragment != null) {
            absPagerFragment.onPrev();
        }
    }

    public final AbsPage getCurrentPage() {
        return getPageAt(this.currentItem);
    }

    public final AbsPage getPreviousPage() {
        return getPageAt(this.currentItem - 1);
    }

    private final AbsPage getPageAt(int position) {
        if (position < 0 || position >= this.pages.size()) {
            return null;
        }
        return this.pages.get(position);
    }

    public static /* synthetic */ void replaceCurrentPage$default(AbsPagerWrapperFragment absPagerWrapperFragment, AbsPage absPage, boolean z, int i, Object obj) {
        if (obj != null) {
            throw new UnsupportedOperationException("Super calls with default arguments not supported in this target, function: replaceCurrentPage");
        }
        if ((i & 2) != 0) {
            z = false;
        }
        absPagerWrapperFragment.replaceCurrentPage(absPage, z);
    }

    public final void replaceCurrentPage(AbsPage replaceWith, boolean clearPreviousPages) {
        Intrinsics.checkNotNullParameter(replaceWith, "replaceWith");
        while (clearPreviousPages && this.currentItem > 0) {
            this.pages.remove(0);
            this.currentItem--;
        }
        this.pages.set(this.currentItem, replaceWith);
        setPage(this.currentItem);
    }

    public final void addPageAt(AbsPage page, int index) {
        Intrinsics.checkNotNullParameter(page, "page");
        if (index < 0) {
            return;
        }
        int i = this.currentItem;
        if (i >= index) {
            this.currentItem = i + 1;
        }
        this.pages.add(index, page);
    }

    public final void restart() {
        this.currentItem = 0;
        setPage(0);
    }

    public void clearPages() {
        this.currentItem = -1;
        this.pages.clear();
    }

    @Override // com.moneyfarm.fragments.AbsPagerFragment.IPagerFragmentParent
    public void goNext() {
        goTo(this.currentItem + 1);
    }

    @Override // com.moneyfarm.fragments.AbsPagerFragment.IPagerFragmentParent
    public void goTo(int position) {
        int i;
        AbsPage currentPage = getCurrentPage();
        int i2 = this.currentItem;
        AbsPage pageAt = getPageAt(position);
        if (pageAt != null && pageAt.skip(this)) {
            this.currentItem = position;
            goNext();
            return;
        }
        if (currentPage == null || !currentPage.clearStackAfterCompletion()) {
            i = position;
        } else {
            i = position;
            while (i > 0) {
                if (!this.pages.isEmpty()) {
                    this.pages.remove(0);
                }
                i--;
                this.currentItem--;
            }
        }
        if (i >= this.pages.size()) {
            onFinished();
        } else {
            setPage(i);
            onPageChanged(i2, position);
        }
    }

    public boolean canGoBack() {
        if (isLoading()) {
            return true;
        }
        AbsPagerFragment absPagerFragment = this.currentFragment;
        if (absPagerFragment != null && absPagerFragment.canGoBack()) {
            return true;
        }
        AbsPage pageAt = getPageAt(this.currentItem - 1);
        if ((pageAt != null && pageAt.noHistory()) || ((pageAt != null && pageAt.skip(this)) || (pageAt != null && pageAt.isFunctionNode()))) {
            this.currentItem--;
            return canGoBack();
        }
        int i = this.currentItem;
        if (i <= 0 || !hasUINodesBefore(i)) {
            return false;
        }
        Trackers.INSTANCE.trackEvent(new TrackableEvent.Back());
        setPage(this.currentItem - 1);
        int i2 = this.currentItem;
        onPageChanged(i2, i2 - 1);
        return true;
    }

    public static /* synthetic */ boolean showClose$default(AbsPagerWrapperFragment absPagerWrapperFragment, int i, int i2, Object obj) {
        if (obj != null) {
            throw new UnsupportedOperationException("Super calls with default arguments not supported in this target, function: showClose");
        }
        if ((i2 & 1) != 0) {
            i = absPagerWrapperFragment.currentItem;
        }
        return absPagerWrapperFragment.showClose(i);
    }

    public boolean showClose(int item) {
        return item == 0 || skipAllUINodesBefore(item);
    }

    private final void setPage(int item) {
        FragmentActivity activity;
        ViewGroup viewGroup;
        View view = getView();
        if (view == null || (activity = getActivity()) == null) {
            return;
        }
        FragmentTransaction beginTransaction = getChildFragmentManager().beginTransaction();
        Intrinsics.checkNotNullExpressionValue(beginTransaction, "beginTransaction(...)");
        AbsPagerFragment.INSTANCE.setTransactionAnimation(this.currentFragment, beginTransaction, this.currentItem, item);
        if (item == this.currentItem && (viewGroup = (ViewGroup) view.findViewById(R.id.fragment_container)) != null) {
            viewGroup.removeAllViews();
        }
        this.currentItem = item;
        AbsPage currentPage = getCurrentPage();
        if (currentPage == null) {
            return;
        }
        AbsPagerFragment fragment = currentPage.getFragment(this);
        if (currentPage.isFunctionNode()) {
            if (!(fragment instanceof AbsPagerFragment)) {
                fragment = null;
            }
            if (fragment != null) {
                fragment.executeFunction(activity, new AbsPagerWrapperFragment$setPage$1(this));
                return;
            }
            return;
        }
        setupToolbarNavigationIcon(showClose(item));
        setupToolbar(fragment.getTitle(), fragment.navigationEnabled());
        showToolbar(fragment.showToolbar(), new AbsPagerWrapperFragment$setPage$2(this, fragment, beginTransaction, view));
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final void setPage$onComplete(AbsPagerWrapperFragment absPagerWrapperFragment, boolean z) {
        if (z) {
            return;
        }
        absPagerWrapperFragment.currentItem = absPagerWrapperFragment.prevUINode();
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final void setPage$continueFlow(AbsPagerWrapperFragment absPagerWrapperFragment, AbsPagerFragment absPagerFragment, FragmentTransaction fragmentTransaction, View view) {
        ButtonSimple btnPrev;
        ButtonSimple btnContinue = absPagerWrapperFragment.getBtnContinue();
        if (btnContinue != null) {
            btnContinue.setText(absPagerFragment.getBtnContinueLabel(), true);
        }
        ButtonSimple btnPrev2 = absPagerWrapperFragment.getBtnPrev();
        if (btnPrev2 != null) {
            btnPrev2.setText(absPagerFragment.getBtnPrevLabel(), true);
        }
        View btnsContainer = absPagerWrapperFragment.getBtnsContainer();
        if (btnsContainer != null) {
            ButtonSimple btnContinue2 = absPagerWrapperFragment.getBtnContinue();
            btnsContainer.setVisibility(((btnContinue2 == null || btnContinue2.getVisibility() != 0) && ((btnPrev = absPagerWrapperFragment.getBtnPrev()) == null || btnPrev.getVisibility() != 0)) ? 8 : 0);
        }
        AbsPagerFragment absPagerFragment2 = absPagerWrapperFragment.currentFragment;
        absPagerWrapperFragment.currentFragment = absPagerFragment;
        if (absPagerFragment2 != null) {
            absPagerFragment2.onHide();
        }
        fragmentTransaction.replace(R.id.fragment_container, absPagerFragment).commitAllowingStateLoss();
        absPagerFragment.onShow(view);
    }

    /* JADX INFO: Access modifiers changed from: protected */
    public final ViewGroup getProgressContainer() {
        View view = getView();
        if (view != null) {
            return (ViewGroup) view.findViewById(R.id.progressContainer);
        }
        return null;
    }

    protected final void refreshCurrentUINode() {
        AbsPage currentPage = getCurrentPage();
        if (currentPage == null || currentPage.isFunctionNode()) {
            return;
        }
        setPage(this.currentItem);
    }

    private final int prevUINode() {
        List<AbsPage> subList = this.pages.subList(0, this.currentItem);
        ListIterator<AbsPage> listIterator = subList.listIterator(subList.size());
        while (listIterator.hasPrevious()) {
            AbsPage previous = listIterator.previous();
            if (!previous.isFunctionNode() && !previous.skip(this)) {
                return listIterator.nextIndex();
            }
        }
        return -1;
    }

    private final boolean hasUINodesBefore(int position) {
        Object obj;
        Iterator<T> it = this.pages.subList(0, position).iterator();
        while (true) {
            if (!it.hasNext()) {
                obj = null;
                break;
            }
            obj = it.next();
            if (!((AbsPage) obj).isFunctionNode()) {
                break;
            }
        }
        return obj != null;
    }

    private final boolean skipAllUINodesBefore(int position) {
        Object obj;
        Iterator<T> it = this.pages.subList(0, position).iterator();
        while (true) {
            if (!it.hasNext()) {
                obj = null;
                break;
            }
            obj = it.next();
            AbsPage absPage = (AbsPage) obj;
            if (!absPage.isFunctionNode() && !absPage.skip(this)) {
                break;
            }
        }
        return obj == null;
    }
}
