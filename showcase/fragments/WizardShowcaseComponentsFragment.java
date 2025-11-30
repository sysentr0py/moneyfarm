package com.moneyfarm.showcase.fragments;

import android.content.Context;
import android.content.res.AssetManager;
import android.os.Bundle;
import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.widget.LinearLayout;
import androidx.constraintlayout.widget.ConstraintLayout;
import androidx.lifecycle.LifecycleOwnerKt;
import androidx.lifecycle.Observer;
import androidx.recyclerview.widget.LinearLayoutManager;
import androidx.recyclerview.widget.RecyclerView;
import com.moneyfarm.MfAbsFragment;
import com.moneyfarm.core.facilities.tracking.TrackableScreen;
import com.moneyfarm.databinding.ScreenWizardshowcaseListBinding;
import com.moneyfarm.showcase.WizardShowcaseViewModel;
import com.moneyfarm.ui.CellSelectionDetailed;
import defpackage.TYPE_HEADER;
import io.sentry.rrweb.RRWebVideoEvent;
import java.util.List;
import kotlin.Metadata;
import kotlin.Unit;
import kotlin.collections.CollectionsKt;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.Reflection;
import org.koin.android.ext.android.AndroidKoinScopeExtKt;
import org.koin.core.parameter.ParametersHolder;
import org.koin.core.parameter.ParametersHolderKt;

/* compiled from: WizardShowcaseComponentsFragment.kt */
@Metadata(d1 = {"\u0000L\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\u0010 \n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u0002\n\u0002\b\u0003\b\u0007\u0018\u00002\u00020\u0001:\u0001\u0019B\u0007¢\u0006\u0004\b\u0002\u0010\u0003J$\u0010\f\u001a\u00020\r2\u0006\u0010\u000e\u001a\u00020\u000f2\b\u0010\u0010\u001a\u0004\u0018\u00010\u00112\b\u0010\u0012\u001a\u0004\u0018\u00010\u0013H\u0016J\b\u0010\u0014\u001a\u00020\u0015H\u0016J\u001a\u0010\u0016\u001a\u00020\u00172\u0006\u0010\u0018\u001a\u00020\r2\b\u0010\u0012\u001a\u0004\u0018\u00010\u0013H\u0016R\u000e\u0010\u0004\u001a\u00020\u0005X\u0082\u0004¢\u0006\u0002\n\u0000R\u001a\u0010\u0006\u001a\u000e\u0012\n\u0012\b\u0012\u0004\u0012\u00020\t0\b0\u0007X\u0082\u0004¢\u0006\u0002\n\u0000R\u000e\u0010\n\u001a\u00020\u000bX\u0082.¢\u0006\u0002\n\u0000¨\u0006\u001a"}, d2 = {"Lcom/moneyfarm/showcase/fragments/WizardShowcaseComponentsFragment;", "Lcom/moneyfarm/MfAbsFragment;", "<init>", "()V", "showcaseViewModel", "Lcom/moneyfarm/showcase/WizardShowcaseViewModel;", "showcaseComponentsObserver", "Landroidx/lifecycle/Observer;", "", "Lcom/moneyfarm/showcase/WizardShowcaseViewModel$ShowcaseComponent;", "binding", "Lcom/moneyfarm/databinding/ScreenWizardshowcaseListBinding;", "onCreateView", "Landroid/view/View;", "inflater", "Landroid/view/LayoutInflater;", RRWebVideoEvent.JsonKeys.CONTAINER, "Landroid/view/ViewGroup;", "savedInstanceState", "Landroid/os/Bundle;", "getTrackableScreen", "Lcom/moneyfarm/core/facilities/tracking/TrackableScreen;", "onViewCreated", "", "view", "Adapter", "app_playStoreRelease"}, k = 1, mv = {2, 2, 0}, xi = ConstraintLayout.LayoutParams.Table.LAYOUT_CONSTRAINT_VERTICAL_CHAINSTYLE)
/* loaded from: classes11.dex */
public final class WizardShowcaseComponentsFragment extends MfAbsFragment {
    public static final int $stable = 8;
    private ScreenWizardshowcaseListBinding binding;
    private final WizardShowcaseViewModel showcaseViewModel = (WizardShowcaseViewModel) AndroidKoinScopeExtKt.getKoinScope(this).get(Reflection.getOrCreateKotlinClass(WizardShowcaseViewModel.class), null, new Function0() { // from class: com.moneyfarm.showcase.fragments.WizardShowcaseComponentsFragment$$ExternalSyntheticLambda1
        @Override // kotlin.jvm.functions.Function0
        public final Object invoke() {
            ParametersHolder showcaseViewModel$lambda$0;
            showcaseViewModel$lambda$0 = WizardShowcaseComponentsFragment.showcaseViewModel$lambda$0(WizardShowcaseComponentsFragment.this);
            return showcaseViewModel$lambda$0;
        }
    });
    private final Observer<List<WizardShowcaseViewModel.ShowcaseComponent>> showcaseComponentsObserver = new Observer() { // from class: com.moneyfarm.showcase.fragments.WizardShowcaseComponentsFragment$$ExternalSyntheticLambda2
        @Override // androidx.lifecycle.Observer
        public final void onChanged(Object obj) {
            WizardShowcaseComponentsFragment.showcaseComponentsObserver$lambda$1(WizardShowcaseComponentsFragment.this, (List) obj);
        }
    };

    /* JADX INFO: Access modifiers changed from: private */
    public static final ParametersHolder showcaseViewModel$lambda$0(WizardShowcaseComponentsFragment wizardShowcaseComponentsFragment) {
        return ParametersHolderKt.parametersOf(LifecycleOwnerKt.getLifecycleScope(wizardShowcaseComponentsFragment));
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final void showcaseComponentsObserver$lambda$1(WizardShowcaseComponentsFragment wizardShowcaseComponentsFragment, List it) {
        Intrinsics.checkNotNullParameter(it, "it");
        ScreenWizardshowcaseListBinding screenWizardshowcaseListBinding = wizardShowcaseComponentsFragment.binding;
        if (screenWizardshowcaseListBinding == null) {
            Intrinsics.throwUninitializedPropertyAccessException("binding");
            screenWizardshowcaseListBinding = null;
        }
        RecyclerView.Adapter adapter = screenWizardshowcaseListBinding.showcaseList.getAdapter();
        Intrinsics.checkNotNull(adapter, "null cannot be cast to non-null type com.moneyfarm.showcase.fragments.WizardShowcaseComponentsFragment.Adapter");
        ((Adapter) adapter).setItems(it);
    }

    @Override // androidx.fragment.app.Fragment
    public View onCreateView(LayoutInflater inflater, ViewGroup container, Bundle savedInstanceState) {
        Intrinsics.checkNotNullParameter(inflater, "inflater");
        ScreenWizardshowcaseListBinding inflate = ScreenWizardshowcaseListBinding.inflate(inflater, container, false);
        Intrinsics.checkNotNullExpressionValue(inflate, "inflate(...)");
        this.binding = inflate;
        ScreenWizardshowcaseListBinding screenWizardshowcaseListBinding = null;
        if (inflate == null) {
            Intrinsics.throwUninitializedPropertyAccessException("binding");
            inflate = null;
        }
        LinearLayout root = inflate.getRoot();
        Intrinsics.checkNotNullExpressionValue(root, "getRoot(...)");
        onInflateView(root);
        MfAbsFragment.setupToolbar$default(this, "Wizard Showcase", false, 2, null);
        ScreenWizardshowcaseListBinding screenWizardshowcaseListBinding2 = this.binding;
        if (screenWizardshowcaseListBinding2 == null) {
            Intrinsics.throwUninitializedPropertyAccessException("binding");
        } else {
            screenWizardshowcaseListBinding = screenWizardshowcaseListBinding2;
        }
        LinearLayout root2 = screenWizardshowcaseListBinding.getRoot();
        Intrinsics.checkNotNullExpressionValue(root2, "getRoot(...)");
        return root2;
    }

    @Override // com.moneyfarm.core.facilities.tracking.ITrackableScreen
    public TrackableScreen getTrackableScreen() {
        return TrackableScreen.UnknownScreen;
    }

    @Override // androidx.fragment.app.Fragment
    public void onViewCreated(View view, Bundle savedInstanceState) {
        Intrinsics.checkNotNullParameter(view, "view");
        super.onViewCreated(view, savedInstanceState);
        ScreenWizardshowcaseListBinding screenWizardshowcaseListBinding = this.binding;
        ScreenWizardshowcaseListBinding screenWizardshowcaseListBinding2 = null;
        if (screenWizardshowcaseListBinding == null) {
            Intrinsics.throwUninitializedPropertyAccessException("binding");
            screenWizardshowcaseListBinding = null;
        }
        screenWizardshowcaseListBinding.showcaseList.setLayoutManager(new LinearLayoutManager(requireContext(), 1, false));
        ScreenWizardshowcaseListBinding screenWizardshowcaseListBinding3 = this.binding;
        if (screenWizardshowcaseListBinding3 == null) {
            Intrinsics.throwUninitializedPropertyAccessException("binding");
        } else {
            screenWizardshowcaseListBinding2 = screenWizardshowcaseListBinding3;
        }
        screenWizardshowcaseListBinding2.showcaseList.setAdapter(new Adapter(this, new Function1() { // from class: com.moneyfarm.showcase.fragments.WizardShowcaseComponentsFragment$$ExternalSyntheticLambda0
            @Override // kotlin.jvm.functions.Function1
            public final Object invoke(Object obj) {
                Unit onViewCreated$lambda$3;
                onViewCreated$lambda$3 = WizardShowcaseComponentsFragment.onViewCreated$lambda$3(WizardShowcaseComponentsFragment.this, (WizardShowcaseViewModel.ShowcaseComponent) obj);
                return onViewCreated$lambda$3;
            }
        }));
        this.showcaseViewModel.getShowcaseComponentsLiveData().observe(getViewLifecycleOwner(), this.showcaseComponentsObserver);
        WizardShowcaseViewModel wizardShowcaseViewModel = this.showcaseViewModel;
        AssetManager assets = getResources().getAssets();
        Intrinsics.checkNotNullExpressionValue(assets, "getAssets(...)");
        wizardShowcaseViewModel.getShowcaseComponentsList(assets);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final Unit onViewCreated$lambda$3(WizardShowcaseComponentsFragment wizardShowcaseComponentsFragment, WizardShowcaseViewModel.ShowcaseComponent it) {
        int size;
        Intrinsics.checkNotNullParameter(it, "it");
        if (!it.getAuthNeeded() && (size = it.getItems().size()) != 0) {
            if (size == 1) {
                WizardShowcaseViewModel.ShowcaseItem showcaseItem = (WizardShowcaseViewModel.ShowcaseItem) CollectionsKt.first((List) it.getItems());
                if (showcaseItem.getType() == WizardShowcaseViewModel.ShowcaseItemType.INJECT_RUNTIME_JSON) {
                    WizardShowcaseRealtimeVariantsFragment.INSTANCE.show(wizardShowcaseComponentsFragment.getActivity());
                } else {
                    WizardShowcaseComponentDetailFragment.INSTANCE.show(wizardShowcaseComponentsFragment.getActivity(), showcaseItem);
                }
            } else {
                WizardShowcaseComponentVariantsFragment.INSTANCE.show(wizardShowcaseComponentsFragment.getActivity(), it);
            }
        }
        return Unit.INSTANCE;
    }

    /* compiled from: WizardShowcaseComponentsFragment.kt */
    @Metadata(d1 = {"\u00008\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0010\u0002\n\u0002\b\u0003\n\u0002\u0010 \n\u0002\b\u0007\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\b\n\u0002\b\u0006\b\u0086\u0004\u0018\u00002\u0010\u0012\f\u0012\n0\u0002R\u00060\u0000R\u00020\u00030\u0001:\u0001\u001aB\u001b\u0012\u0012\u0010\u0004\u001a\u000e\u0012\u0004\u0012\u00020\u0006\u0012\u0004\u0012\u00020\u00070\u0005¢\u0006\u0004\b\b\u0010\tJ \u0010\u0011\u001a\n0\u0002R\u00060\u0000R\u00020\u00032\u0006\u0010\u0012\u001a\u00020\u00132\u0006\u0010\u0014\u001a\u00020\u0015H\u0016J\b\u0010\u0016\u001a\u00020\u0015H\u0016J \u0010\u0017\u001a\u00020\u00072\u000e\u0010\u0018\u001a\n0\u0002R\u00060\u0000R\u00020\u00032\u0006\u0010\u0019\u001a\u00020\u0015H\u0016R\u001a\u0010\u0004\u001a\u000e\u0012\u0004\u0012\u00020\u0006\u0012\u0004\u0012\u00020\u00070\u0005X\u0082\u0004¢\u0006\u0002\n\u0000R0\u0010\f\u001a\b\u0012\u0004\u0012\u00020\u00060\u000b2\f\u0010\n\u001a\b\u0012\u0004\u0012\u00020\u00060\u000b@FX\u0086\u000e¢\u0006\u000e\n\u0000\u001a\u0004\b\r\u0010\u000e\"\u0004\b\u000f\u0010\u0010¨\u0006\u001b"}, d2 = {"Lcom/moneyfarm/showcase/fragments/WizardShowcaseComponentsFragment$Adapter;", "Landroidx/recyclerview/widget/RecyclerView$Adapter;", "Lcom/moneyfarm/showcase/fragments/WizardShowcaseComponentsFragment$Adapter$ViewHolder;", "Lcom/moneyfarm/showcase/fragments/WizardShowcaseComponentsFragment;", "callback", "Lkotlin/Function1;", "Lcom/moneyfarm/showcase/WizardShowcaseViewModel$ShowcaseComponent;", "", "<init>", "(Lcom/moneyfarm/showcase/fragments/WizardShowcaseComponentsFragment;Lkotlin/jvm/functions/Function1;)V", "value", "", "items", "getItems", "()Ljava/util/List;", "setItems", "(Ljava/util/List;)V", "onCreateViewHolder", "parent", "Landroid/view/ViewGroup;", "viewType", "", "getItemCount", "onBindViewHolder", "holder", "position", "ViewHolder", "app_playStoreRelease"}, k = 1, mv = {2, 2, 0}, xi = ConstraintLayout.LayoutParams.Table.LAYOUT_CONSTRAINT_VERTICAL_CHAINSTYLE)
    /* loaded from: classes11.dex */
    public final class Adapter extends RecyclerView.Adapter<ViewHolder> {
        private final Function1<WizardShowcaseViewModel.ShowcaseComponent, Unit> callback;
        private List<WizardShowcaseViewModel.ShowcaseComponent> items;
        final /* synthetic */ WizardShowcaseComponentsFragment this$0;

        /* JADX WARN: Multi-variable type inference failed */
        public Adapter(WizardShowcaseComponentsFragment wizardShowcaseComponentsFragment, Function1<? super WizardShowcaseViewModel.ShowcaseComponent, Unit> callback) {
            Intrinsics.checkNotNullParameter(callback, "callback");
            this.this$0 = wizardShowcaseComponentsFragment;
            this.callback = callback;
            this.items = CollectionsKt.emptyList();
        }

        public final List<WizardShowcaseViewModel.ShowcaseComponent> getItems() {
            return this.items;
        }

        public final void setItems(List<WizardShowcaseViewModel.ShowcaseComponent> value) {
            Intrinsics.checkNotNullParameter(value, "value");
            this.items = value;
            notifyDataSetChanged();
        }

        @Override // androidx.recyclerview.widget.RecyclerView.Adapter
        public ViewHolder onCreateViewHolder(ViewGroup parent, int viewType) {
            Intrinsics.checkNotNullParameter(parent, "parent");
            Context context = parent.getContext();
            Intrinsics.checkNotNullExpressionValue(context, "getContext(...)");
            return new ViewHolder(this, new CellSelectionDetailed(context));
        }

        @Override // androidx.recyclerview.widget.RecyclerView.Adapter
        /* renamed from: getItemCount */
        public int getGlobalSize() {
            return this.items.size();
        }

        @Override // androidx.recyclerview.widget.RecyclerView.Adapter
        public void onBindViewHolder(ViewHolder holder, int position) {
            Intrinsics.checkNotNullParameter(holder, "holder");
            holder.bind(this.items.get(position), this.callback);
        }

        /* compiled from: WizardShowcaseComponentsFragment.kt */
        @Metadata(d1 = {"\u0000$\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0010\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\b\u0086\u0004\u0018\u00002\u00020\u0001B\u000f\u0012\u0006\u0010\u0002\u001a\u00020\u0003¢\u0006\u0004\b\u0004\u0010\u0005J\"\u0010\u0006\u001a\u00020\u00072\u0006\u0010\b\u001a\u00020\t2\u0012\u0010\n\u001a\u000e\u0012\u0004\u0012\u00020\t\u0012\u0004\u0012\u00020\u00070\u000bR\u000e\u0010\u0002\u001a\u00020\u0003X\u0082\u0004¢\u0006\u0002\n\u0000¨\u0006\f"}, d2 = {"Lcom/moneyfarm/showcase/fragments/WizardShowcaseComponentsFragment$Adapter$ViewHolder;", "Landroidx/recyclerview/widget/RecyclerView$ViewHolder;", "view", "Lcom/moneyfarm/ui/CellSelectionDetailed;", "<init>", "(Lcom/moneyfarm/showcase/fragments/WizardShowcaseComponentsFragment$Adapter;Lcom/moneyfarm/ui/CellSelectionDetailed;)V", "bind", "", "component", "Lcom/moneyfarm/showcase/WizardShowcaseViewModel$ShowcaseComponent;", "callback", "Lkotlin/Function1;", "app_playStoreRelease"}, k = 1, mv = {2, 2, 0}, xi = ConstraintLayout.LayoutParams.Table.LAYOUT_CONSTRAINT_VERTICAL_CHAINSTYLE)
        /* loaded from: classes11.dex */
        public final class ViewHolder extends RecyclerView.ViewHolder {
            final /* synthetic */ Adapter this$0;
            private final CellSelectionDetailed view;

            /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
            public ViewHolder(Adapter adapter, CellSelectionDetailed view) {
                super(view);
                Intrinsics.checkNotNullParameter(view, "view");
                this.this$0 = adapter;
                this.view = view;
                TYPE_HEADER.setRecyclerViewLayoutParams(view);
            }

            public final void bind(final WizardShowcaseViewModel.ShowcaseComponent component, final Function1<? super WizardShowcaseViewModel.ShowcaseComponent, Unit> callback) {
                String str;
                Intrinsics.checkNotNullParameter(component, "component");
                Intrinsics.checkNotNullParameter(callback, "callback");
                CellSelectionDetailed.setHeader$default(this.view, component.getTitle(), false, 2, null);
                CellSelectionDetailed cellSelectionDetailed = this.view;
                if (component.getAuthNeeded()) {
                    str = "⛔    Works only for logged-in users";
                } else {
                    int size = component.getItems().size();
                    if (size == 0) {
                        str = "⛏    Not yet supported in Wizard Showcase";
                    } else if (size == 1) {
                        str = "";
                    } else {
                        str = component.getItems().size() + " variants";
                    }
                }
                CellSelectionDetailed.setFooter$default(cellSelectionDetailed, str, false, 2, null);
                this.view.setOnClickListener(new View.OnClickListener() { // from class: com.moneyfarm.showcase.fragments.WizardShowcaseComponentsFragment$Adapter$ViewHolder$$ExternalSyntheticLambda0
                    @Override // android.view.View.OnClickListener
                    public final void onClick(View view) {
                        Function1.this.invoke(component);
                    }
                });
            }
        }
    }
}
