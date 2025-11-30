package com.moneyfarm.sections.newproductintro.detail;

import android.content.Context;
import androidx.constraintlayout.widget.ConstraintLayout;
import androidx.recyclerview.widget.RecyclerView;
import com.moneyfarm.databinding.EntryProductIntroDetailMarkdownSectionBinding;
import com.moneyfarm.designSystem.R;
import com.moneyfarm.ds.components.MarkdownView;
import com.moneyfarm.sections.newproductintro.detail.data.ProductIntro;
import kotlin.Metadata;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.functions.Function2;
import kotlin.jvm.internal.Intrinsics;

/* compiled from: ProductIntroDetailMarkdownSectionViewHolder.kt */
@Metadata(d1 = {"\u0000\u001e\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0010\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\b\u0007\u0018\u00002\u00020\u0001B\u000f\u0012\u0006\u0010\u0002\u001a\u00020\u0003¢\u0006\u0004\b\u0004\u0010\u0005J\u000e\u0010\u0006\u001a\u00020\u00072\u0006\u0010\b\u001a\u00020\tR\u000e\u0010\u0002\u001a\u00020\u0003X\u0082\u0004¢\u0006\u0002\n\u0000¨\u0006\n"}, d2 = {"Lcom/moneyfarm/sections/newproductintro/detail/ProductIntroDetailMarkdownSectionViewHolder;", "Landroidx/recyclerview/widget/RecyclerView$ViewHolder;", "binding", "Lcom/moneyfarm/databinding/EntryProductIntroDetailMarkdownSectionBinding;", "<init>", "(Lcom/moneyfarm/databinding/EntryProductIntroDetailMarkdownSectionBinding;)V", "bind", "", "data", "Lcom/moneyfarm/sections/newproductintro/detail/data/ProductIntro$MarkdownSection;", "app_playStoreRelease"}, k = 1, mv = {2, 2, 0}, xi = ConstraintLayout.LayoutParams.Table.LAYOUT_CONSTRAINT_VERTICAL_CHAINSTYLE)
/* loaded from: classes10.dex */
public final class ProductIntroDetailMarkdownSectionViewHolder extends RecyclerView.ViewHolder {
    public static final int $stable = 8;
    private final EntryProductIntroDetailMarkdownSectionBinding binding;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public ProductIntroDetailMarkdownSectionViewHolder(EntryProductIntroDetailMarkdownSectionBinding binding) {
        super(binding.getRoot());
        Intrinsics.checkNotNullParameter(binding, "binding");
        this.binding = binding;
        MarkdownView.setTextColorRes$default(binding.markdown, Integer.valueOf(R.color.TextParagraphRegular), null, 2, null);
        MarkdownView markdownView = binding.infoFooterMarkdown;
        markdownView.setTextStyle(Integer.valueOf(R.style.Body2));
        MarkdownView.setTextColorRes$default(markdownView, Integer.valueOf(R.color.TextParagraphLight), null, 2, null);
        markdownView.setLinkColorRes(Integer.valueOf(R.color.TextParagraphLight));
    }

    public final void bind(ProductIntro.MarkdownSection data) {
        Intrinsics.checkNotNullParameter(data, "data");
        MarkdownView.setText$default(this.binding.markdown, data.getMarkdown(), null, null, 6, null);
        final MarkdownView markdownView = this.binding.infoFooterMarkdown;
        String infoFooterText = data.getInfoFooterText();
        if (infoFooterText != null) {
            final Function2<Context, String, Boolean> infoFooterLinkHandler = data.getInfoFooterLinkHandler();
            MarkdownView.setText$default(markdownView, infoFooterText, null, infoFooterLinkHandler != null ? new Function1() { // from class: com.moneyfarm.sections.newproductintro.detail.ProductIntroDetailMarkdownSectionViewHolder$$ExternalSyntheticLambda0
                @Override // kotlin.jvm.functions.Function1
                public final Object invoke(Object obj) {
                    boolean bind$lambda$6$lambda$4$lambda$3$lambda$2;
                    bind$lambda$6$lambda$4$lambda$3$lambda$2 = ProductIntroDetailMarkdownSectionViewHolder.bind$lambda$6$lambda$4$lambda$3$lambda$2(Function2.this, markdownView, (String) obj);
                    return Boolean.valueOf(bind$lambda$6$lambda$4$lambda$3$lambda$2);
                }
            } : null, 2, null);
            Intrinsics.checkNotNull(markdownView);
            markdownView.setVisibility(0);
            return;
        }
        MarkdownView.setText$default(markdownView, null, null, null, 6, null);
        Intrinsics.checkNotNull(markdownView);
        markdownView.setVisibility(8);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final boolean bind$lambda$6$lambda$4$lambda$3$lambda$2(Function2 function2, MarkdownView markdownView, String str) {
        if (str == null) {
            return false;
        }
        Context context = markdownView.getContext();
        Intrinsics.checkNotNullExpressionValue(context, "getContext(...)");
        return ((Boolean) function2.invoke(context, str)).booleanValue();
    }
}
