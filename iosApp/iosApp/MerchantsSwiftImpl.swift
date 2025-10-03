//
// Created by Artem Lobachev on 01.10.2025.
//

import Foundation
import ComposeApp

public final class MerchantsSwiftImpl: Merchants {

    // Internal state (mutation is possible)
    private var merchants: [MerchantModel]
    private var _selectedTags: Set<String> = []

    // Init
    public init(merchants: [MerchantModel]) {
        self.merchants = merchants
    }

    // Properties
    public var allMerchants: [MerchantModel] {
        merchants
    }

    public var selectedMerchants: [MerchantModel] {
        _selectedTags.isEmpty ? merchants : filterByAnyTags()
    }

    public var allTags: Set<String> {
        Set(merchants.flatMap {
            $0.tags
        })
    }

    public var selectedTags: Set<String> {
        _selectedTags
    }

    // Operations implemented by default
    public func add(merchant: MerchantModel) {
        merchants.append(merchant)
    }

    public func toggleTag(tag: String) {
        // Insert returns (inserted: Bool, memberAfterInsert: String)
        let insertResult = _selectedTags.insert(tag)
        if insertResult.inserted == false {
            _selectedTags.remove(tag)
        }
    }

    public func clearSelectedTags() {
        _selectedTags.removeAll()
    }

    // Extensibility via strategy pattern
    public func filterWith(rule: MerchantRule) -> [MerchantModel] {
        merchants.filter {
            rule.matches(m: $0)
        }
    }

    // MARK: - Private helpers

    private func filterByAllTags() -> [MerchantModel] {
        merchants.filter { merchant in
            Set(merchant.tags).isSuperset(of: _selectedTags)
        }
    }

    private func filterByAnyTags() -> [MerchantModel] {
        merchants.filter { merchant in
            merchant.tags.contains(where: { _selectedTags.contains($0) })
        }
    }
}
