package com.moneyfarm.sections.developeroptions.fragments;

import android.content.Context;
import android.os.Bundle;
import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import androidx.constraintlayout.widget.ConstraintLayout;
import androidx.exifinterface.media.ExifInterface;
import androidx.fragment.app.Fragment;
import androidx.recyclerview.widget.LinearLayoutManager;
import androidx.recyclerview.widget.RecyclerView;
import com.google.firebase.remoteconfig.RemoteConfigConstants;
import com.moneyfarm.R;
import com.moneyfarm.ds.components.MarkdownView;
import com.moneyfarm.sections.developeroptions.DeveloperOptionsActivity;
import com.moneyfarm.sections.developeroptions.fragments.DevOptsAbsSubSectionFragment;
import com.moneyfarm.sections.developeroptions.fragments.DevOptsAbsSubSectionFragment.Entry;
import com.moneyfarm.ui.SelectionBaseView;
import defpackage.TYPE_HEADER;
import defpackage.isNotAttached;
import io.sentry.rrweb.RRWebVideoEvent;
import kotlin.Metadata;
import kotlin.Unit;
import kotlin.jvm.internal.Intrinsics;

/* compiled from: DevOptsAbsSubSectionFragment.kt */
@Metadata(d1 = {"\u00004\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0010\u0011\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\b'\u0018\u0000*\b\b\u0000\u0010\u0001*\u00020\u00022\u00020\u0003:\u0002\u0011\u0012B\u0007¢\u0006\u0004\b\u0004\u0010\u0005J\u0013\u0010\u0006\u001a\b\u0012\u0004\u0012\u00028\u00000\u0007H&¢\u0006\u0002\u0010\bJ&\u0010\t\u001a\u0004\u0018\u00010\n2\u0006\u0010\u000b\u001a\u00020\f2\b\u0010\r\u001a\u0004\u0018\u00010\u000e2\b\u0010\u000f\u001a\u0004\u0018\u00010\u0010H\u0016¨\u0006\u0013"}, d2 = {"Lcom/moneyfarm/sections/developeroptions/fragments/DevOptsAbsSubSectionFragment;", ExifInterface.GPS_DIRECTION_TRUE, "Lcom/moneyfarm/sections/developeroptions/fragments/DevOptsAbsSubSectionFragment$Entry;", "Landroidx/fragment/app/Fragment;", "<init>", "()V", RemoteConfigConstants.ResponseFieldKey.ENTRIES, "", "()[Lcom/moneyfarm/sections/developeroptions/fragments/DevOptsAbsSubSectionFragment$Entry;", "onCreateView", "Landroid/view/View;", "inflater", "Landroid/view/LayoutInflater;", RRWebVideoEvent.JsonKeys.CONTAINER, "Landroid/view/ViewGroup;", "savedInstanceState", "Landroid/os/Bundle;", "Entry", "ViewHolderItem", "app_playStoreRelease"}, k = 1, mv = {2, 2, 0}, xi = ConstraintLayout.LayoutParams.Table.LAYOUT_CONSTRAINT_VERTICAL_CHAINSTYLE)
/* loaded from: classes10.dex */
public abstract class DevOptsAbsSubSectionFragment<T extends Entry> extends Fragment {
    public static final int $stable = 8;

    /* compiled from: DevOptsAbsSubSectionFragment.kt */
    @Metadata(d1 = {"\u0000\u0010\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0018\u0002\n\u0000\bf\u0018\u00002\u00020\u0001J\b\u0010\u0002\u001a\u00020\u0003H&¨\u0006\u0004À\u0006\u0003"}, d2 = {"Lcom/moneyfarm/sections/developeroptions/fragments/DevOptsAbsSubSectionFragment$Entry;", "", "toMode", "Lcom/moneyfarm/sections/developeroptions/DeveloperOptionsActivity$Mode;", "app_playStoreRelease"}, k = 1, mv = {2, 2, 0}, xi = ConstraintLayout.LayoutParams.Table.LAYOUT_CONSTRAINT_VERTICAL_CHAINSTYLE)
    /* loaded from: classes10.dex */
    public interface Entry {
        DeveloperOptionsActivity.Mode toMode();
    }

    public abstract T[] entries();

    /* compiled from: DevOptsAbsSubSectionFragment.kt */
    @Metadata(d1 = {"\u0000\u001e\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0010\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\b\u0001\u0018\u00002\u00020\u0001B\u000f\u0012\u0006\u0010\u0002\u001a\u00020\u0003¢\u0006\u0004\b\u0004\u0010\u0005J\u000e\u0010\u0006\u001a\u00020\u00072\u0006\u0010\b\u001a\u00020\t¨\u0006\n"}, d2 = {"Lcom/moneyfarm/sections/developeroptions/fragments/DevOptsAbsSubSectionFragment$ViewHolderItem;", "Landroidx/recyclerview/widget/RecyclerView$ViewHolder;", "context", "Landroid/content/Context;", "<init>", "(Landroid/content/Context;)V", "setItem", "", "entry", "Lcom/moneyfarm/sections/developeroptions/fragments/DevOptsAbsSubSectionFragment$Entry;", "app_playStoreRelease"}, k = 1, mv = {2, 2, 0}, xi = ConstraintLayout.LayoutParams.Table.LAYOUT_CONSTRAINT_VERTICAL_CHAINSTYLE)
    /* loaded from: classes10.dex */
    public static final class ViewHolderItem extends RecyclerView.ViewHolder {
        public static final int $stable = 8;

        /* JADX WARN: Illegal instructions before constructor call */
        /*
            Code decompiled incorrectly, please refer to instructions dump.
        */
        public ViewHolderItem(Context context) {
            super(r1);
            Intrinsics.checkNotNullParameter(context, "context");
            SelectionBaseView selectionBaseView = new SelectionBaseView(context, null, 0, 6, null);
            MarkdownView markdownView = new MarkdownView(context, null, 2, null);
            isNotAttached.setupPadding(markdownView, Integer.valueOf(R.dimen.CommonMargin16), Integer.valueOf(R.dimen.CommonMargin12), Integer.valueOf(R.dimen.CommonMargin16), Integer.valueOf(R.dimen.CommonMargin12));
            selectionBaseView.setContent(markdownView);
            View view = this.itemView;
            Intrinsics.checkNotNull(view, "null cannot be cast to non-null type com.moneyfarm.ui.SelectionBaseView");
            View itemView = this.itemView;
            Intrinsics.checkNotNullExpressionValue(itemView, "itemView");
            TYPE_HEADER.setRecyclerViewLayoutParams(itemView);
            View findViewById = this.itemView.findViewById(R.id.ui_component_selection_view_container);
            if (findViewById != null) {
                isNotAttached.setupPadding(findViewById, Integer.valueOf(R.dimen.CommonMargin0), Integer.valueOf(R.dimen.CommonMargin0), Integer.valueOf(R.dimen.CommonMargin12), Integer.valueOf(R.dimen.CommonMargin0));
            }
            View itemView2 = this.itemView;
            Intrinsics.checkNotNullExpressionValue(itemView2, "itemView");
            isNotAttached.setupMargins(itemView2, Integer.valueOf(R.dimen.CommonMargin16), Integer.valueOf(R.dimen.CommonMargin4), Integer.valueOf(R.dimen.CommonMargin16), Integer.valueOf(R.dimen.CommonMargin4));
        }

        public final void setItem(Entry entry) {
            Intrinsics.checkNotNullParameter(entry, "entry");
            View view = this.itemView;
            Intrinsics.checkNotNull(view, "null cannot be cast to non-null type com.moneyfarm.ui.SelectionBaseView");
            DeveloperOptionsActivity.Mode mode = entry.toMode();
            View content = ((SelectionBaseView) view).getContent();
            Intrinsics.checkNotNull(content, "null cannot be cast to non-null type com.moneyfarm.ds.components.MarkdownView");
            MarkdownView.setText$default((MarkdownView) content, mode.getText(), null, null, 6, null);
            this.itemView.setOnClickListener(mode.getListener());
        }
    }

    @Override // androidx.fragment.app.Fragment
    public View onCreateView(LayoutInflater inflater, ViewGroup container, Bundle savedInstanceState) {
        Intrinsics.checkNotNullParameter(inflater, "inflater");
        if (container == null) {
            return null;
        }
        DeveloperOptionsActivity.Mode mode = DeveloperOptionsActivity.Mode.DesignSystem;
        RecyclerView recyclerView = new RecyclerView(container.getContext());
        isNotAttached.setupPadding(recyclerView, Integer.valueOf(R.dimen.CommonMargin0), Integer.valueOf(R.dimen.CommonMargin12), Integer.valueOf(R.dimen.CommonMargin0), Integer.valueOf(R.dimen.CommonMargin12));
        recyclerView.setClipToPadding(false);
        recyclerView.setLayoutManager(new LinearLayoutManager(recyclerView.getContext(), 1, false));
        recyclerView.setAdapter(new RecyclerView.Adapter<RecyclerView.ViewHolder>(this) { // from class: com.moneyfarm.sections.developeroptions.fragments.DevOptsAbsSubSectionFragment$onCreateView$1$1
            final /* synthetic */ DevOptsAbsSubSectionFragment<T> this$0;

            /* JADX INFO: Access modifiers changed from: package-private */
            {
                this.this$0 = this;
            }

            @Override // androidx.recyclerview.widget.RecyclerView.Adapter
            public RecyclerView.ViewHolder onCreateViewHolder(ViewGroup parent, int viewType) {
                Intrinsics.checkNotNullParameter(parent, "parent");
                Context context = parent.getContext();
                Intrinsics.checkNotNullExpressionValue(context, "getContext(...)");
                return new DevOptsAbsSubSectionFragment.ViewHolderItem(context);
            }

            @Override // androidx.recyclerview.widget.RecyclerView.Adapter
            public void onBindViewHolder(RecyclerView.ViewHolder holder, int position) {
                Intrinsics.checkNotNullParameter(holder, "holder");
                ((DevOptsAbsSubSectionFragment.ViewHolderItem) holder).setItem(this.this$0.entries()[position]);
            }

            @Override // androidx.recyclerview.widget.RecyclerView.Adapter
            /* renamed from: getItemCount */
            public int getGlobalSize() {
                return this.this$0.entries().length;
            }
        });
        Unit unit = Unit.INSTANCE;
        return DeveloperOptionsActivity.INSTANCE.setupView(this, mode, inflater, container, recyclerView);
    }
}
